package defpackage;

import sun.misc.Unsafe;
public abstract class fmi {
    public static boolean a(Unsafe unsafe, api apiVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(apiVar, j, obj, obj2)) {
            if (unsafe.getObject(apiVar, j) != obj && unsafe.getObject(apiVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
