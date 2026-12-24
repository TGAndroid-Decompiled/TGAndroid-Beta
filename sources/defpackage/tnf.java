package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class tnf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, xuf xufVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(xufVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(xufVar) != obj && atomicReferenceFieldUpdater.get(xufVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
