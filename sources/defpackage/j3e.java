package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class j3e {
    public static zd6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new zd6(new ce6(lh0.i(configuration)));
        }
        return zd6.a(configuration.locale);
    }
}
