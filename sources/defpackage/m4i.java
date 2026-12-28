package defpackage;

import sun.misc.Unsafe;
public abstract class m4i {
    public static boolean a(Unsafe unsafe, gmg gmgVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(gmgVar, j, obj, obj2)) {
            if (unsafe.getObject(gmgVar, j) != obj && unsafe.getObject(gmgVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
