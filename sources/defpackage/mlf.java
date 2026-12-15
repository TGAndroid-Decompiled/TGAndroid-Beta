package defpackage;

import sun.misc.Unsafe;
public abstract class mlf {
    public static boolean a(Unsafe unsafe, nrf nrfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(nrfVar, j, obj, obj2)) {
            if (unsafe.getObject(nrfVar, j) != obj && unsafe.getObject(nrfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
