package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class lih {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, nnh nnhVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(nnhVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(nnhVar) != obj && atomicReferenceFieldUpdater.get(nnhVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
