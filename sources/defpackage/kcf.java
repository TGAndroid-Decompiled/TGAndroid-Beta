package defpackage;

import sun.misc.Unsafe;
public abstract class kcf {
    public static boolean a(Unsafe unsafe, ujf ujfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(ujfVar, j, obj, obj2)) {
            if (unsafe.getObject(ujfVar, j) != obj && unsafe.getObject(ujfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
