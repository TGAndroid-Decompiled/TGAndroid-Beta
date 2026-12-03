package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class s5e {
    public static sf6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new sf6(new vf6(ji0.j(configuration)));
        }
        return sf6.a(configuration.locale);
    }
}
