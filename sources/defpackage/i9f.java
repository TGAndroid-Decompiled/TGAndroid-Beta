package defpackage;

import java.lang.reflect.Method;
public abstract class i9f {
    public static void a(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = u76.a;
            if (num != null && num.intValue() < 19) {
                Method method = fw8.a;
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
