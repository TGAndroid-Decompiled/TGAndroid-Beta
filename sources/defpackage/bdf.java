package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class bdf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, hff hffVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(hffVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(hffVar) != obj && atomicReferenceFieldUpdater.get(hffVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
