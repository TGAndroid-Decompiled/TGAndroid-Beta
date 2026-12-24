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
public abstract class iq3 {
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

    public static void b(LinkedHashMap linkedHashMap) {
        try {
            ti6 ti6Var = wi6.D0().B;
            if (ti6Var != null && !TextUtils.isEmpty(ti6Var.c)) {
                a(linkedHashMap, Locale.forLanguageTag(ti6Var.c.replace('_', '-')));
            }
            a(linkedHashMap, wi6.D0().y);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public static void c(LinkedHashMap linkedHashMap, Context context) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
            if (inputMethodManager != null) {
                a(linkedHashMap, j(inputMethodManager.getCurrentInputMethodSubtype()));
                String string = Settings.Secure.getString(context.getContentResolver(), "default_input_method");
                for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                    if (TextUtils.equals(inputMethodInfo.getId(), string)) {
                        for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                            a(linkedHashMap, j(inputMethodSubtype));
                        }
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public static void d(LinkedHashMap linkedHashMap, int i) {
        TLRPC.User f;
        hb1 e;
        ArrayList arrayList;
        try {
            if (znc.q(i) && (f = znc.h(i).f()) != null && !TextUtils.isEmpty(f.phone) && (e = mh8.g().e(f.phone)) != null && (arrayList = e.a) != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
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
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    Locale locale = availableLocales[i3];
                                    if (str.equalsIgnoreCase(locale.getCountry())) {
                                        a(linkedHashMap, locale);
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    public static void e(LinkedHashMap linkedHashMap) {
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                LocaleList locales = Resources.getSystem().getConfiguration().getLocales();
                for (int i = 0; i < locales.size(); i++) {
                    a(linkedHashMap, locales.get(i));
                }
            }
            a(linkedHashMap, Locale.getDefault());
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public static ArrayList f(Context context, int i, long j) {
        ArrayList arrayList = (ArrayList) a.get(Long.valueOf(j));
        if (arrayList != null && !arrayList.isEmpty()) {
            return new ArrayList(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c(linkedHashMap, context);
        if (linkedHashMap.isEmpty()) {
            e(linkedHashMap);
            b(linkedHashMap);
            d(linkedHashMap, i);
        }
        return new ArrayList(linkedHashMap.values());
    }

    public static ArrayList g(long j) {
        ArrayList arrayList = (ArrayList) a.get(Long.valueOf(j));
        if (arrayList != null) {
            return new ArrayList(arrayList);
        }
        return new ArrayList();
    }

    public static ArrayList h(Context context) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c(linkedHashMap, context);
        if (linkedHashMap.isEmpty()) {
            int i = znc.t0;
            e(linkedHashMap);
            b(linkedHashMap);
            d(linkedHashMap, i);
        }
        return new ArrayList(linkedHashMap.values());
    }

    public static boolean i(String str, String str2) {
        if (str != null && str2 != null) {
            return Locale.forLanguageTag(str.replace('_', '-')).getLanguage().equals(Locale.forLanguageTag(str2.replace('_', '-')).getLanguage());
        }
        return false;
    }

    public static Locale j(InputMethodSubtype inputMethodSubtype) {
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
