package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class s5e {
    public static qf6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new qf6(new tf6(ii0.j(configuration)));
        }
        return qf6.a(configuration.locale);
    }
}
