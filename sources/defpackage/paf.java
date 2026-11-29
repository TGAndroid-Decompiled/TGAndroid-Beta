package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class paf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ycf ycfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ycfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ycfVar) != obj && atomicReferenceFieldUpdater.get(ycfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
