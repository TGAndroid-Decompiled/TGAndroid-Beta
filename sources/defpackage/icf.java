package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class icf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ujf ujfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ujfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ujfVar) != obj && atomicReferenceFieldUpdater.get(ujfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
