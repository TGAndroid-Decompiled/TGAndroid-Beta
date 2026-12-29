package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class mgh {
    public static hj6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new hj6(new kj6(kj0.j(configuration)));
        }
        return hj6.a(configuration.locale);
    }
}
