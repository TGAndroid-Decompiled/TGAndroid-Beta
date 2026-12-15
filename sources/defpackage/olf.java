package defpackage;

import sun.misc.Unsafe;
public abstract class olf {
    public static boolean a(Unsafe unsafe, prf prfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(prfVar, j, obj, obj2)) {
            if (unsafe.getObject(prfVar, j) != obj && unsafe.getObject(prfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
