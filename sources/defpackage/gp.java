package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;
public abstract class gp {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (!locales.equals(locales2)) {
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    public static sf6 b(Configuration configuration) {
        return sf6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(sf6 sf6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(sf6Var.a.a()));
    }

    public static void d(Configuration configuration, sf6 sf6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(sf6Var.a.a()));
    }
}
