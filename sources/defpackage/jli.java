package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class jli {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gii giiVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(giiVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(giiVar) != obj && atomicReferenceFieldUpdater.get(giiVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
