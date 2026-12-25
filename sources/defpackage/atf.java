package defpackage;

import sun.misc.Unsafe;
public abstract class atf {
    public static boolean a(Unsafe unsafe, jbe jbeVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(jbeVar, j, obj, obj2)) {
            if (unsafe.getObject(jbeVar, j) != obj && unsafe.getObject(jbeVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
