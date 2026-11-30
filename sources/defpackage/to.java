package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;
public abstract class to {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (!locales.equals(locales2)) {
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    public static uc6 b(Configuration configuration) {
        return uc6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(uc6 uc6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(uc6Var.a.a()));
    }

    public static void d(Configuration configuration, uc6 uc6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(uc6Var.a.a()));
    }
}
