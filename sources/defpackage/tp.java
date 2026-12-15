package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;
public abstract class tp {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (!locales.equals(locales2)) {
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    public static hi6 b(Configuration configuration) {
        return hi6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(hi6 hi6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(hi6Var.a.a()));
    }

    public static void d(Configuration configuration, hi6 hi6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(hi6Var.a.a()));
    }
}
