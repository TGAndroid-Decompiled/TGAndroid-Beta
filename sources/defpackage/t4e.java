package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class t4e {
    public static xe6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new xe6(new af6(vh0.j(configuration)));
        }
        return xe6.a(configuration.locale);
    }
}
