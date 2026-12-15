package defpackage;

import sun.misc.Unsafe;
public abstract class rgf {
    public static boolean a(Unsafe unsafe, izd izdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(izdVar, j, obj, obj2)) {
            if (unsafe.getObject(izdVar, j) != obj && unsafe.getObject(izdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
