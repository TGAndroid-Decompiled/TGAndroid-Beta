package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class b8i {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, aqg aqgVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(aqgVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(aqgVar) != obj && atomicReferenceFieldUpdater.get(aqgVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
