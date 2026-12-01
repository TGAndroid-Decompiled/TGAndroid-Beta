package defpackage;

import sun.misc.Unsafe;
public abstract class tef {
    public static boolean a(Unsafe unsafe, zlf zlfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(zlfVar, j, obj, obj2)) {
            if (unsafe.getObject(zlfVar, j) != obj && unsafe.getObject(zlfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
