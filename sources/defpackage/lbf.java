package defpackage;

import sun.misc.Unsafe;
public abstract class lbf {
    public static boolean a(Unsafe unsafe, hud hudVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(hudVar, j, obj, obj2)) {
            if (unsafe.getObject(hudVar, j) != obj && unsafe.getObject(hudVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
