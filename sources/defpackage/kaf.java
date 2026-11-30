package defpackage;

import sun.misc.Unsafe;
public abstract class kaf {
    public static boolean a(Unsafe unsafe, gtd gtdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(gtdVar, j, obj, obj2)) {
            if (unsafe.getObject(gtdVar, j) != obj && unsafe.getObject(gtdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
