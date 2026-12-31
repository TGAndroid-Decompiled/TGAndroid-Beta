package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;
public abstract class hq {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (!locales.equals(locales2)) {
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    public static tf6 b(Configuration configuration) {
        return tf6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(tf6 tf6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(tf6Var.a.a()));
    }

    public static void d(Configuration configuration, tf6 tf6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(tf6Var.a.a()));
    }
}
