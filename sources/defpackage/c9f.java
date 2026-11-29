package defpackage;

import sun.misc.Unsafe;
public abstract class c9f {
    public static boolean a(Unsafe unsafe, asd asdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(asdVar, j, obj, obj2)) {
            if (unsafe.getObject(asdVar, j) != obj && unsafe.getObject(asdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
