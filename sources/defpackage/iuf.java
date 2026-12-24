package defpackage;

import sun.misc.Unsafe;
public abstract class iuf {
    public static boolean a(Unsafe unsafe, rce rceVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(rceVar, j, obj, obj2)) {
            if (unsafe.getObject(rceVar, j) != obj && unsafe.getObject(rceVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
