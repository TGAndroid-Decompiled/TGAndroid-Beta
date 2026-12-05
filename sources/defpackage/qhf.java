package defpackage;

import sun.misc.Unsafe;
public abstract class qhf {
    public static boolean a(Unsafe unsafe, rof rofVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(rofVar, j, obj, obj2)) {
            if (unsafe.getObject(rofVar, j) != obj && unsafe.getObject(rofVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
