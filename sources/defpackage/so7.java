package defpackage;

import android.os.Build;
import java.lang.reflect.Method;
public final class so7 {
    public Method a;
    public Method b;
    public Method c;

    public so7(Method method, Method method2, Method method3) {
        this.a = method;
        this.b = method2;
        this.c = method3;
    }

    public static void a() {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
    }
}
