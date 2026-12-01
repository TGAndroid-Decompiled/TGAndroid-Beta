package defpackage;

import sun.misc.Unsafe;
public abstract class pbf {
    public static boolean a(Unsafe unsafe, lud ludVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(ludVar, j, obj, obj2)) {
            if (unsafe.getObject(ludVar, j) != obj && unsafe.getObject(ludVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
