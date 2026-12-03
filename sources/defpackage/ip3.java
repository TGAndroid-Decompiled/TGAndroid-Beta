package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.LocaleList;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public abstract class ip3 {
    public static final HashMap a = new HashMap();

    public static void a(LinkedHashMap linkedHashMap, Locale locale) {
        if (locale != null) {
            String language = locale.getLanguage();
            if (!TextUtils.isEmpty(language) && !"und".equals(language) && !linkedHashMap.containsKey(language)) {
                String country = locale.getCountry();
                if (TextUtils.isEmpty(country) && Build.VERSION.SDK_INT >= 24) {
                    country = ULocale.addLikelySubtags(a3.a(language)).getCountry();
                }
                if (country == null) {
                    country = "";
                }
                linkedHashMap.put(language, new Locale(language, country).toLanguageTag());
            }
        }
    }

    public static void b(LinkedHashMap linkedHashMap, int i) {
        TLRPC.User f;
        wa1 e;
        ArrayList arrayList;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                LocaleList locales = Resources.getSystem().getConfiguration().getLocales();
                for (int i2 = 0; i2 < locales.size(); i2++) {
                    a(linkedHashMap, locales.get(i2));
                }
            }
            a(linkedHashMap, Locale.getDefault());
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        try {
            mf6 mf6Var = pf6.D0().B;
            if (mf6Var != null && !TextUtils.isEmpty(mf6Var.c)) {
                a(linkedHashMap, Locale.forLanguageTag(mf6Var.c.replace('_', '-')));
            }
            a(linkedHashMap, pf6.D0().y);
        } catch (Exception e3) {
            ve4.g(e3, true);
        }
        try {
            if (ygc.q(i) && (f = ygc.h(i).f()) != null && !TextUtils.isEmpty(f.phone) && (e = fc8.g().e(f.phone)) != null && (arrayList = e.a) != null) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    String str = (String) obj;
                    if (!TextUtils.isEmpty(str)) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            ULocale addLikelySubtags = ULocale.addLikelySubtags(new ULocale("und-" + str));
                            if (!TextUtils.isEmpty(addLikelySubtags.getLanguage()) && !"und".equals(addLikelySubtags.getLanguage())) {
                                a(linkedHashMap, new Locale(addLikelySubtags.getLanguage(), str));
                            }
                        } else {
                            Locale[] availableLocales = Locale.getAvailableLocales();
                            int length = availableLocales.length;
                            int i4 = 0;
                            while (true) {
                                if (i4 < length) {
                                    Locale locale = availableLocales[i4];
                                    if (str.equalsIgnoreCase(locale.getCountry())) {
                                        a(linkedHashMap, locale);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e4) {
            ve4.g(e4, true);
        }
    }

    public static void c(LinkedHashMap linkedHashMap, Context context) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
            if (inputMethodManager != null) {
                a(linkedHashMap, h(inputMethodManager.getCurrentInputMethodSubtype()));
                String string = Settings.Secure.getString(context.getContentResolver(), "default_input_method");
                for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                    if (TextUtils.equals(inputMethodInfo.getId(), string)) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            a(linkedHashMap, h(inputMethodSubtype));
                        }
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public static ArrayList d(Context context, int i, long j) {
        ArrayList arrayList = (ArrayList) a.get(Long.valueOf(j));
        if (arrayList != null && !arrayList.isEmpty()) {
            return new ArrayList(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c(linkedHashMap, context);
        if (linkedHashMap.isEmpty()) {
            b(linkedHashMap, i);
        }
        return new ArrayList(linkedHashMap.values());
    }

    public static ArrayList e(long j) {
        ArrayList arrayList = (ArrayList) a.get(Long.valueOf(j));
        if (arrayList != null) {
            return new ArrayList(arrayList);
        }
        return new ArrayList();
    }

    public static ArrayList f(Context context) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c(linkedHashMap, context);
        if (linkedHashMap.isEmpty()) {
            b(linkedHashMap, ygc.t0);
        }
        return new ArrayList(linkedHashMap.values());
    }

    public static boolean g(String str, String str2) {
        if (str != null && str2 != null) {
            return Locale.forLanguageTag(str.replace('_', '-')).getLanguage().equals(Locale.forLanguageTag(str2.replace('_', '-')).getLanguage());
        }
        return false;
    }

    public static Locale h(InputMethodSubtype inputMethodSubtype) {
        String str;
        if (inputMethodSubtype == null || !"keyboard".equals(inputMethodSubtype.getMode())) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            str = inputMethodSubtype.getLanguageTag();
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            String locale = inputMethodSubtype.getLocale();
            if (locale == null) {
                str = null;
            } else {
                str = locale.replace('_', '-');
            }
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Locale.forLanguageTag(str);
    }
}
