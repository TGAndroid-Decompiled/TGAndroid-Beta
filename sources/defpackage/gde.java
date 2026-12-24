package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class gde {
    public static yi6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new yi6(new bj6(ui0.j(configuration)));
        }
        return yi6.a(configuration.locale);
    }
}
