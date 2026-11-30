package defpackage;

import sun.misc.Unsafe;
public abstract class q8f {
    public static boolean a(Unsafe unsafe, ord ordVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(ordVar, j, obj, obj2)) {
            if (unsafe.getObject(ordVar, j) != obj && unsafe.getObject(ordVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
