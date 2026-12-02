package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class vff {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, dnf dnfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dnfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(dnfVar) != obj && atomicReferenceFieldUpdater.get(dnfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
