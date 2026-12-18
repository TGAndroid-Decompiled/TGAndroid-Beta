package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class urf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, cae caeVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(caeVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(caeVar) != obj && atomicReferenceFieldUpdater.get(caeVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
