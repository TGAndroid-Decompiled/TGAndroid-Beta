package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;
public abstract class uq {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (!locales.equals(locales2)) {
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    public static zo6 b(Configuration configuration) {
        return zo6.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(zo6 zo6Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(zo6Var.a.a()));
    }

    public static void d(Configuration configuration, zo6 zo6Var) {
        configuration.setLocales(LocaleList.forLanguageTags(zo6Var.a.a()));
    }
}
