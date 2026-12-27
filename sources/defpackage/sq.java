package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;
public abstract class sq {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (!locales.equals(locales2)) {
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    public static so6 b(Configuration configuration) {
        return so6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(so6 so6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(so6Var.a.a()));
    }

    public static void d(Configuration configuration, so6 so6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(so6Var.a.a()));
    }
}
