package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class g8e {
    public static mh6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new mh6(new ph6(ti0.j(configuration)));
        }
        return mh6.a(configuration.locale);
    }
}
