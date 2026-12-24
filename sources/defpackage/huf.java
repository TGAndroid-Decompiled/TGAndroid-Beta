package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class huf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, rce rceVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(rceVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(rceVar) != obj && atomicReferenceFieldUpdater.get(rceVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
