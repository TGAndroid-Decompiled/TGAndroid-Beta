package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class nbf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, lud ludVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ludVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ludVar) != obj && atomicReferenceFieldUpdater.get(ludVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
