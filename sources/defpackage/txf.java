package defpackage;

import sun.misc.Unsafe;
public abstract class txf {
    public static boolean a(Unsafe unsafe, y2g y2gVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(y2gVar, j, obj, obj2)) {
            if (unsafe.getObject(y2gVar, j) != obj && unsafe.getObject(y2gVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
