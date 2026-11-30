package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class e1e {
    public static uc6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new uc6(new xc6(lh0.i(configuration)));
        }
        return uc6.a(configuration.locale);
    }
}
