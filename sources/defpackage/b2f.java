package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class b2f {
    public static zo6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new zo6(new cp6(gk0.j(configuration)));
        }
        return zo6.a(configuration.locale);
    }
}
