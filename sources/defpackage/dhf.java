package defpackage;

import sun.misc.Unsafe;
public abstract class dhf {
    public static boolean a(Unsafe unsafe, uzd uzdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(uzdVar, j, obj, obj2)) {
            if (unsafe.getObject(uzdVar, j) != obj && unsafe.getObject(uzdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
