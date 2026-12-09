package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class eff {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, xxd xxdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(xxdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(xxdVar) != obj && atomicReferenceFieldUpdater.get(xxdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
