package defpackage;

import sun.misc.Unsafe;
public abstract class bhf {
    public static boolean a(Unsafe unsafe, szd szdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(szdVar, j, obj, obj2)) {
            if (unsafe.getObject(szdVar, j) != obj && unsafe.getObject(szdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
