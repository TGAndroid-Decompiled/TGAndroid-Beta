package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class ncf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kvd kvdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(kvdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(kvdVar) != obj && atomicReferenceFieldUpdater.get(kvdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
