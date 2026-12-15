package defpackage;

import sun.misc.Unsafe;
public abstract class klf {
    public static boolean a(Unsafe unsafe, lrf lrfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(lrfVar, j, obj, obj2)) {
            if (unsafe.getObject(lrfVar, j) != obj && unsafe.getObject(lrfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
