package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class mlg {
    public static so6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new so6(new vo6(dk0.j(configuration)));
        }
        return so6.a(configuration.locale);
    }
}
