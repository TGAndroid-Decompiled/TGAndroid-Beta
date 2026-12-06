package defpackage;

import sun.misc.Unsafe;
public abstract class lef {
    public static boolean a(Unsafe unsafe, exd exdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(exdVar, j, obj, obj2)) {
            if (unsafe.getObject(exdVar, j) != obj && unsafe.getObject(exdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
