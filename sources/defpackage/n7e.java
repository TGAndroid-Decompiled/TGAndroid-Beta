package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class n7e {
    public static hg6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new hg6(new kg6(oi0.j(configuration)));
        }
        return hg6.a(configuration.locale);
    }
}
