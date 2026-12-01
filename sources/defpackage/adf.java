package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class adf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gff gffVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(gffVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(gffVar) != obj && atomicReferenceFieldUpdater.get(gffVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
