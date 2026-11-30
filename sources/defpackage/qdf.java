package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class qdf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, alf alfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(alfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(alfVar) != obj && atomicReferenceFieldUpdater.get(alfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
