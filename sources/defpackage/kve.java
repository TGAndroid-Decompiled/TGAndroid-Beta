package defpackage;

import java.lang.reflect.Method;
public abstract class kve {
    public static void a(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = c16.a;
            if (num != null && num.intValue() < 19) {
                Method method = wn8.a;
                if (method != null) {
                    method.invoke(th, th2);
                    return;
                }
                return;
            }
            th.addSuppressed(th2);
        }
    }
}
