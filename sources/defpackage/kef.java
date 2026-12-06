package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class kef {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, exd exdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(exdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(exdVar) != obj && atomicReferenceFieldUpdater.get(exdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
