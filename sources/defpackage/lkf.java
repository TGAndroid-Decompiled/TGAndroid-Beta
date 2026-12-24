package defpackage;

import sun.misc.Unsafe;
public abstract class lkf {
    public static boolean a(Unsafe unsafe, g3e g3eVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(g3eVar, j, obj, obj2)) {
            if (unsafe.getObject(g3eVar, j) != obj && unsafe.getObject(g3eVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
