package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class ngh {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, sgh sghVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(sghVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(sghVar) != obj && atomicReferenceFieldUpdater.get(sghVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
