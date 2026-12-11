package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;
public abstract class sp {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (!locales.equals(locales2)) {
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    public static lh6 b(Configuration configuration) {
        return lh6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(lh6 lh6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(lh6Var.a.a()));
    }

    public static void d(Configuration configuration, lh6 lh6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(lh6Var.a.a()));
    }
}
