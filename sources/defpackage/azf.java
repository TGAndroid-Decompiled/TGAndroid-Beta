package defpackage;

import sun.misc.Unsafe;
public abstract class azf {
    public static boolean a(Unsafe unsafe, h4g h4gVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(h4gVar, j, obj, obj2)) {
            if (unsafe.getObject(h4gVar, j) != obj && unsafe.getObject(h4gVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
