package defpackage;

import sun.misc.Unsafe;
public abstract class vrf {
    public static boolean a(Unsafe unsafe, cae caeVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(caeVar, j, obj, obj2)) {
            if (unsafe.getObject(caeVar, j) != obj && unsafe.getObject(caeVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
