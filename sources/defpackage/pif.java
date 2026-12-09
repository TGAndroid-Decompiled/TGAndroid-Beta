package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class pif {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, qpf qpfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(qpfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(qpfVar) != obj && atomicReferenceFieldUpdater.get(qpfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
