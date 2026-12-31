package defpackage;

import android.icu.util.ULocale;
import android.os.Build;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodSubtype;
import java.util.Currency;
import java.util.LinkedHashSet;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Wallet.c;
public final class b53 {
    public final int a;
    public final c b;
    public boolean c;
    public dqd d;
    public String e = "en";
    public String f;

    public b53(c cVar) {
        this.b = cVar;
        this.a = cVar.a;
        try {
            this.f = a.b.getSharedPreferences("gram_wallet", 0).getString("currency", g());
        } catch (Exception e) {
            qe4.e("[gram-wallet] failed to load currency prefs", e);
        }
        if (!TextUtils.equals(g(), "USD")) {
            f();
        }
    }

    public static void a(LinkedHashSet linkedHashSet, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Currency currency = Currency.getInstance(new Locale("", str.toUpperCase(Locale.US)));
                if (currency != null) {
                    linkedHashSet.add(currency.getCurrencyCode());
                }
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    public static void b(LinkedHashSet linkedHashSet, InputMethodSubtype inputMethodSubtype) {
        String str;
        if (inputMethodSubtype != null && "keyboard".equals(inputMethodSubtype.getMode())) {
            if (Build.VERSION.SDK_INT >= 24) {
                str = inputMethodSubtype.getLanguageTag();
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                str = inputMethodSubtype.getLocale();
            }
            if (!TextUtils.isEmpty(str)) {
                c(linkedHashSet, Locale.forLanguageTag(str.replace('_', '-')));
            }
        }
    }

    public static void c(LinkedHashSet linkedHashSet, Locale locale) {
        if (locale == null) {
            return;
        }
        String country = locale.getCountry();
        if (TextUtils.isEmpty(country) && Build.VERSION.SDK_INT >= 24) {
            country = ULocale.addLikelySubtags(ULocale.forLocale(locale)).getCountry();
        }
        a(linkedHashSet, country);
    }

    public static String d(String str, Locale locale) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int i = 0;
        while (i < str.length()) {
            int codePointAt = str.codePointAt(i);
            int charCount = Character.charCount(codePointAt) + i;
            if (Character.isLetter(codePointAt)) {
                return str.substring(0, i) + str.substring(i, charCount).toUpperCase(locale) + str.substring(charCount);
            }
            i = charCount;
        }
        return str;
    }

    public static mub e() {
        ?? tLObject = new TLObject();
        tLObject.currency = "USD";
        tLObject.rate = 1.0d;
        tLObject.title = rf6.M0(2131742553, null);
        tLObject.symbol = "$";
        tLObject.thousandsSeparator = ",";
        tLObject.decimalSeparator = ".";
        tLObject.symbolLeft = true;
        tLObject.spaceBetween = false;
        tLObject.dropZeros = false;
        tLObject.exp = 2;
        return tLObject;
    }

    public final dqd f() {
        String str;
        if (this.d == null) {
            if (this.c) {
                return null;
            }
            this.c = true;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(new e9e((byte) 5), new mc((byte) 0), new z82(this, (byte) 16));
        } else {
            Locale locale = rf6.D0().y;
            if (locale == null || TextUtils.isEmpty(locale.getLanguage())) {
                str = "en";
            } else {
                str = locale.getLanguage();
            }
            if (!TextUtils.equals(this.e, str)) {
                boolean equals = TextUtils.equals(str, "en");
                for (int i = 0; i < this.d.rates.size(); i++) {
                    mub mubVar = this.d.rates.get(i);
                    if (mubVar != null) {
                        mubVar.translatedTitle = null;
                        if (!equals && !TextUtils.isEmpty(mubVar.currency)) {
                            try {
                                mubVar.translatedTitle = d(Currency.getInstance(mubVar.currency).getDisplayName(locale), locale);
                            } catch (IllegalArgumentException unused) {
                            }
                        }
                    }
                }
                this.e = str;
            }
        }
        return this.d;
    }

    public final String g() {
        String str = this.f;
        if (str == null) {
            return "USD";
        }
        return str;
    }

    public final double h() {
        String g = g();
        if (TextUtils.equals(g, "USD")) {
            return 1.0d;
        }
        if (this.d != null) {
            for (int i = 0; i < this.d.rates.size(); i++) {
                mub mubVar = this.d.rates.get(i);
                if (TextUtils.equals(mubVar.currency, g)) {
                    return mubVar.rate;
                }
            }
            return 0.0d;
        }
        return 0.0d;
    }

    public final String i() {
        String g = g();
        dqd f = f();
        if (f != null) {
            for (int i = 0; i < f.rates.size(); i++) {
                mub mubVar = f.rates.get(i);
                if (TextUtils.equals(mubVar.currency, g)) {
                    if (TextUtils.isEmpty(mubVar.translatedTitle)) {
                        return mubVar.title;
                    }
                    return mubVar.translatedTitle;
                }
            }
            return "";
        }
        return "";
    }

    public final mub j() {
        String g = g();
        if (this.d == null) {
            if (TextUtils.equals(g, "USD")) {
                return e();
            }
            return null;
        }
        for (int i = 0; i < this.d.rates.size(); i++) {
            mub mubVar = this.d.rates.get(i);
            if (TextUtils.equals(mubVar.currency, g)) {
                return mubVar;
            }
        }
        return null;
    }
}
