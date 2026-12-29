package defpackage;

import sun.misc.Unsafe;
public abstract class kdi {
    public static boolean a(Unsafe unsafe, phi phiVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(phiVar, j, obj, obj2)) {
            if (unsafe.getObject(phiVar, j) != obj && unsafe.getObject(phiVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
