package defpackage;

import sun.misc.Unsafe;
public abstract class pcf {
    public static boolean a(Unsafe unsafe, kvd kvdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(kvdVar, j, obj, obj2)) {
            if (unsafe.getObject(kvdVar, j) != obj && unsafe.getObject(kvdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
