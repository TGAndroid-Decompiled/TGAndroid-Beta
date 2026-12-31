package defpackage;

import android.os.SystemClock;
import org.telegram.messenger.a;
import sun.misc.Unsafe;
public abstract class ps3 {
    public static double a;
    public static long b;
    public static final xt2 c = new xt2("CLOSED", (byte) 4);

    public static final Object a(j3a j3aVar, long j, vu4 vu4Var) {
        while (true) {
            j3a j3aVar2 = j3aVar;
            while (true) {
                if (j3aVar2.d >= j && !j3aVar2.d()) {
                    return j3aVar2;
                }
                Object objectVolatile = jy.a.getObjectVolatile(j3aVar2, as2.a);
                xt2 xt2Var = c;
                if (objectVolatile == xt2Var) {
                    return xt2Var;
                }
                j3aVar = (j3a) ((as2) objectVolatile);
                if (j3aVar == null) {
                    j3a j3aVar3 = (j3a) vu4Var.invoke(Long.valueOf(j3aVar2.d + 1), j3aVar2);
                    while (true) {
                        Unsafe unsafe = jy.a;
                        long j2 = as2.a;
                        if (unsafe.compareAndSwapObject(j3aVar2, j2, (Object) null, j3aVar3)) {
                            if (j3aVar2.d()) {
                                j3aVar2.e();
                            }
                            j3aVar2 = j3aVar3;
                        } else if (unsafe.getObjectVolatile(j3aVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static synchronized long b() {
        synchronized (ps3.class) {
            if (b != 0 && SystemClock.elapsedRealtime() - b <= 60000) {
                return (long) a;
            }
            return fb3.d(a.b).b();
        }
    }
}
