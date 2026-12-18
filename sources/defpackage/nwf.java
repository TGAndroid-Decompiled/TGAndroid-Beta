package defpackage;

import sun.misc.Unsafe;
public abstract class nwf {
    public static boolean a(Unsafe unsafe, v1g v1gVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(v1gVar, j, obj, obj2)) {
            if (unsafe.getObject(v1gVar, j) != obj && unsafe.getObject(v1gVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
