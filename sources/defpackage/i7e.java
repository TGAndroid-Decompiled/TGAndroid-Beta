package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class i7e {
    public static cg6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new cg6(new fg6(ji0.j(configuration)));
        }
        return cg6.a(configuration.locale);
    }
}
