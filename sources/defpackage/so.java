package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;
public abstract class so {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (!locales.equals(locales2)) {
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    public static we6 b(Configuration configuration) {
        return we6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(we6 we6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(we6Var.a.a()));
    }

    public static void d(Configuration configuration, we6 we6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(we6Var.a.a()));
    }
}
