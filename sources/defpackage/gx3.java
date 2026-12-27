package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.a;
import sun.misc.Unsafe;
public abstract class gx3 {
    public static double a;
    public static long b;
    public static final dy2 c = new dy2("CLOSED", (byte) 3);

    public static final Object a(jha jhaVar, long j, k15 k15Var) {
        while (true) {
            jha jhaVar2 = jhaVar;
            while (true) {
                if (jhaVar2.d >= j && !jhaVar2.d()) {
                    return jhaVar2;
                }
                Object objectVolatile = cz.a.getObjectVolatile(jhaVar2, ew2.a);
                dy2 dy2Var = c;
                if (objectVolatile == dy2Var) {
                    return dy2Var;
                }
                jhaVar = (jha) ((ew2) objectVolatile);
                if (jhaVar == null) {
                    jha jhaVar3 = (jha) k15Var.invoke(Long.valueOf(jhaVar2.d + 1), jhaVar2);
                    while (true) {
                        Unsafe unsafe = cz.a;
                        long j2 = ew2.a;
                        if (unsafe.compareAndSwapObject(jhaVar2, j2, (Object) null, jhaVar3)) {
                            if (jhaVar2.d()) {
                                jhaVar2.e();
                            }
                            jhaVar2 = jhaVar3;
                        } else if (unsafe.getObjectVolatile(jhaVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static synchronized long b() {
        synchronized (gx3.class) {
            if (b != 0 && SystemClock.elapsedRealtime() - b <= 60000) {
                return (long) a;
            }
            return qf3.d(a.b).b();
        }
    }
}
