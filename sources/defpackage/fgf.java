package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class fgf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, bif bifVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(bifVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(bifVar) != obj && atomicReferenceFieldUpdater.get(bifVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
