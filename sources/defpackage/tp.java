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

    public static ji6 b(Configuration configuration) {
        return ji6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(ji6 ji6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(ji6Var.a.a()));
    }

    public static void d(Configuration configuration, ji6 ji6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(ji6Var.a.a()));
    }
}
