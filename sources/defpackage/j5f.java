package defpackage;

import android.os.Build;
public abstract class j5f {
    public static boolean a() {
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }
}
