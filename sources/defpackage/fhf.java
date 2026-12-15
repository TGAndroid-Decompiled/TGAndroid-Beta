package defpackage;

import sun.misc.Unsafe;
public abstract class fhf {
    public static boolean a(Unsafe unsafe, wzd wzdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(wzdVar, j, obj, obj2)) {
            if (unsafe.getObject(wzdVar, j) != obj && unsafe.getObject(wzdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
