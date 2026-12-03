package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class uff {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, cnf cnfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(cnfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(cnfVar) != obj && atomicReferenceFieldUpdater.get(cnfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
