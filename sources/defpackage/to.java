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

    public static zd6 b(Configuration configuration) {
        return zd6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(zd6 zd6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(zd6Var.a.a()));
    }

    public static void d(Configuration configuration, zd6 zd6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(zd6Var.a.a()));
    }
}
