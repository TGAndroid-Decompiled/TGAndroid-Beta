package defpackage;

import sun.misc.Unsafe;
public abstract class obf {
    public static boolean a(Unsafe unsafe, kud kudVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(kudVar, j, obj, obj2)) {
            if (unsafe.getObject(kudVar, j) != obj && unsafe.getObject(kudVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
