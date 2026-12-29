package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.a;
import sun.misc.Unsafe;
public abstract class fu3 {
    public static double a;
    public static long b;
    public static final mv2 c = new mv2("CLOSED", (byte) 3);

    public static final Object a(k9a k9aVar, long j, lx4 lx4Var) {
        while (true) {
            k9a k9aVar2 = k9aVar;
            while (true) {
                if (k9aVar2.d >= j && !k9aVar2.d()) {
                    return k9aVar2;
                }
                Object objectVolatile = ny.a.getObjectVolatile(k9aVar2, qt2.a);
                mv2 mv2Var = c;
                if (objectVolatile == mv2Var) {
                    return mv2Var;
                }
                k9aVar = (k9a) ((qt2) objectVolatile);
                if (k9aVar == null) {
                    k9a k9aVar3 = (k9a) lx4Var.invoke(Long.valueOf(k9aVar2.d + 1), k9aVar2);
                    while (true) {
                        Unsafe unsafe = ny.a;
                        long j2 = qt2.a;
                        if (unsafe.compareAndSwapObject(k9aVar2, j2, (Object) null, k9aVar3)) {
                            if (k9aVar2.d()) {
                                k9aVar2.e();
                            }
                            k9aVar2 = k9aVar3;
                        } else if (unsafe.getObjectVolatile(k9aVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static synchronized long b() {
        synchronized (fu3.class) {
            if (b != 0 && SystemClock.elapsedRealtime() - b <= 60000) {
                return (long) a;
            }
            return uc3.d(a.b).b();
        }
    }
}
