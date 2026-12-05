package defpackage;

import sun.misc.Unsafe;
public abstract class fef {
    public static boolean a(Unsafe unsafe, zwd zwdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(zwdVar, j, obj, obj2)) {
            if (unsafe.getObject(zwdVar, j) != obj && unsafe.getObject(zwdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
