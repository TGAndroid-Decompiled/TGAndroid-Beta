package defpackage;

import sun.misc.Unsafe;
public abstract class sdh {
    public static boolean a(Unsafe unsafe, zvf zvfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(zvfVar, j, obj, obj2)) {
            if (unsafe.getObject(zvfVar, j) != obj && unsafe.getObject(zvfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
