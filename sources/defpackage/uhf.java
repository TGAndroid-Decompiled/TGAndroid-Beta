package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class uhf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, xof xofVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(xofVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(xofVar) != obj && atomicReferenceFieldUpdater.get(xofVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
