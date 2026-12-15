package defpackage;

import sun.misc.Unsafe;
public abstract class alf {
    public static boolean a(Unsafe unsafe, brf brfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(brfVar, j, obj, obj2)) {
            if (unsafe.getObject(brfVar, j) != obj && unsafe.getObject(brfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
