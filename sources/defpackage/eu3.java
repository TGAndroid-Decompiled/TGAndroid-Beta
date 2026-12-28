package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.a;
import sun.misc.Unsafe;
public abstract class eu3 {
    public static double a;
    public static long b;
    public static final lv2 c = new lv2("CLOSED", (byte) 3);

    public static final Object a(p7a p7aVar, long j, kx4 kx4Var) {
        while (true) {
            p7a p7aVar2 = p7aVar;
            while (true) {
                if (p7aVar2.d >= j && !p7aVar2.d()) {
                    return p7aVar2;
                }
                Object objectVolatile = ny.a.getObjectVolatile(p7aVar2, pt2.a);
                lv2 lv2Var = c;
                if (objectVolatile == lv2Var) {
                    return lv2Var;
                }
                p7aVar = (p7a) ((pt2) objectVolatile);
                if (p7aVar == null) {
                    p7a p7aVar3 = (p7a) kx4Var.invoke(Long.valueOf(p7aVar2.d + 1), p7aVar2);
                    while (true) {
                        Unsafe unsafe = ny.a;
                        long j2 = pt2.a;
                        if (unsafe.compareAndSwapObject(p7aVar2, j2, (Object) null, p7aVar3)) {
                            if (p7aVar2.d()) {
                                p7aVar2.e();
                            }
                            p7aVar2 = p7aVar3;
                        } else if (unsafe.getObjectVolatile(p7aVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static synchronized long b() {
        synchronized (eu3.class) {
            if (b != 0 && SystemClock.elapsedRealtime() - b <= 60000) {
                return (long) a;
            }
            return tc3.d(a.b).b();
        }
    }
}
