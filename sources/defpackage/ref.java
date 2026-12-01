package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class ref {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, zlf zlfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(zlfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(zlfVar) != obj && atomicReferenceFieldUpdater.get(zlfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
