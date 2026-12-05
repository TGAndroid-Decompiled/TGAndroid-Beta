package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class eef {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, zwd zwdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(zwdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(zwdVar) != obj && atomicReferenceFieldUpdater.get(zwdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
