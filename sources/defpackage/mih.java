package defpackage;

import sun.misc.Unsafe;
public abstract class mih {
    public static boolean a(Unsafe unsafe, nnh nnhVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(nnhVar, j, obj, obj2)) {
            if (unsafe.getObject(nnhVar, j) != obj && unsafe.getObject(nnhVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
