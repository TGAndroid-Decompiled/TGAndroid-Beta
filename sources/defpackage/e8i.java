package defpackage;

import sun.misc.Unsafe;
public abstract class e8i {
    public static boolean a(Unsafe unsafe, aqg aqgVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(aqgVar, j, obj, obj2)) {
            if (unsafe.getObject(aqgVar, j) != obj && unsafe.getObject(aqgVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
