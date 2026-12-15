package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class dhf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, wzd wzdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(wzdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(wzdVar) != obj && atomicReferenceFieldUpdater.get(wzdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
