package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;
public abstract class fq {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (!locales.equals(locales2)) {
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    public static hj6 b(Configuration configuration) {
        return hj6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(hj6 hj6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(hj6Var.a.a()));
    }

    public static void d(Configuration configuration, hj6 hj6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(hj6Var.a.a()));
    }
}
