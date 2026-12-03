package defpackage;

import sun.misc.Unsafe;
public abstract class ocf {
    public static boolean a(Unsafe unsafe, jvd jvdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(jvdVar, j, obj, obj2)) {
            if (unsafe.getObject(jvdVar, j) != obj && unsafe.getObject(jvdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
