package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class l4i {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gmg gmgVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(gmgVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(gmgVar) != obj && atomicReferenceFieldUpdater.get(gmgVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
