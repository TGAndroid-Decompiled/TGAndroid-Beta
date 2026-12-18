package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class nze {
    public static qn6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new qn6(new tn6(gj0.j(configuration)));
        }
        return qn6.a(configuration.locale);
    }
}
