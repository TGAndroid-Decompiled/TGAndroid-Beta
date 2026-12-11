package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class hif {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ipf ipfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ipfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ipfVar) != obj && atomicReferenceFieldUpdater.get(ipfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
