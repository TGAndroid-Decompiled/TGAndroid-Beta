package defpackage;

import sun.misc.Unsafe;
public abstract class fff {
    public static boolean a(Unsafe unsafe, xxd xxdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(xxdVar, j, obj, obj2)) {
            if (unsafe.getObject(xxdVar, j) != obj && unsafe.getObject(xxdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
