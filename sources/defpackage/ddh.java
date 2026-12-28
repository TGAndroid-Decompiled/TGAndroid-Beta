package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class ddh {
    public static mi6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new mi6(new pi6(kj0.j(configuration)));
        }
        return mi6.a(configuration.locale);
    }
}
