package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class fmf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, bof bofVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(bofVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(bofVar) != obj && atomicReferenceFieldUpdater.get(bofVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
