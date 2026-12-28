package defpackage;

import sun.misc.Unsafe;
public abstract class s9i {
    public static boolean a(Unsafe unsafe, vdi vdiVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(vdiVar, j, obj, obj2)) {
            if (unsafe.getObject(vdiVar, j) != obj && unsafe.getObject(vdiVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
