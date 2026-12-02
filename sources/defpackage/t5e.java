package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class t5e {
    public static rf6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new rf6(new uf6(ii0.j(configuration)));
        }
        return rf6.a(configuration.locale);
    }
}
