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
public final class q63 {
    public final int a;
    public final c b;
    public boolean c;
    public ohd d;
    public String e = "en";
    public String f;

    public q63(c cVar) {
        this.b = cVar;
        this.a = cVar.a;
        try {
            this.f = a.b.getSharedPreferences("gram_wallet", 0).getString("currency", g());
        } catch (Exception e) {
            ug4.e("[gram-wallet] failed to load currency prefs", e);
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

    public static c0c e() {
        ?? tLObject = new TLObject();
        tLObject.currency = "USD";
        tLObject.rate = 1.0d;
        tLObject.title = fj6.M0(2131742555, null);
        tLObject.symbol = "$";
        tLObject.thousandsSeparator = ",";
        tLObject.decimalSeparator = ".";
        tLObject.symbolLeft = true;
        tLObject.spaceBetween = false;
        tLObject.dropZeros = false;
        tLObject.exp = 2;
        return tLObject;
    }

    public final ohd f() {
        String str;
        if (this.d == null) {
            if (this.c) {
                return null;
            }
            this.c = true;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(new r0e((byte) 4), new lc((byte) 0), new ga2(this, (byte) 16));
        } else {
            Locale locale = fj6.D0().y;
            if (locale == null || TextUtils.isEmpty(locale.getLanguage())) {
                str = "en";
            } else {
                str = locale.getLanguage();
            }
            if (!TextUtils.equals(this.e, str)) {
                boolean equals = TextUtils.equals(str, "en");
                for (int i = 0; i < this.d.rates.size(); i++) {
                    c0c c0cVar = this.d.rates.get(i);
                    if (c0cVar != null) {
                        c0cVar.translatedTitle = null;
                        if (!equals && !TextUtils.isEmpty(c0cVar.currency)) {
                            try {
                                c0cVar.translatedTitle = d(Currency.getInstance(c0cVar.currency).getDisplayName(locale), locale);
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
                c0c c0cVar = this.d.rates.get(i);
                if (TextUtils.equals(c0cVar.currency, g)) {
                    return c0cVar.rate;
                }
            }
            return 0.0d;
        }
        return 0.0d;
    }

    public final String i() {
        String g = g();
        ohd f = f();
        if (f != null) {
            for (int i = 0; i < f.rates.size(); i++) {
                c0c c0cVar = f.rates.get(i);
                if (TextUtils.equals(c0cVar.currency, g)) {
                    if (TextUtils.isEmpty(c0cVar.translatedTitle)) {
                        return c0cVar.title;
                    }
                    return c0cVar.translatedTitle;
                }
            }
            return "";
        }
        return "";
    }

    public final c0c j() {
        String g = g();
        if (this.d == null) {
            if (TextUtils.equals(g, "USD")) {
                return e();
            }
            return null;
        }
        for (int i = 0; i < this.d.rates.size(); i++) {
            c0c c0cVar = this.d.rates.get(i);
            if (TextUtils.equals(c0cVar.currency, g)) {
                return c0cVar;
            }
        }
        return null;
    }
}
