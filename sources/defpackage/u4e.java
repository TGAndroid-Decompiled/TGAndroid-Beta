package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class u4e {
    public static we6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new we6(new ze6(vh0.j(configuration)));
        }
        return we6.a(configuration.locale);
    }
}
