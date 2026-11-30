package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class daf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, mcf mcfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(mcfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(mcfVar) != obj && atomicReferenceFieldUpdater.get(mcfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
