package defpackage;

import sun.misc.Unsafe;
public abstract class sdf {
    public static boolean a(Unsafe unsafe, alf alfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(alfVar, j, obj, obj2)) {
            if (unsafe.getObject(alfVar, j) != obj && unsafe.getObject(alfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
