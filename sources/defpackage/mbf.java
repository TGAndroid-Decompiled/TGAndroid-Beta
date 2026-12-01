package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class mbf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kud kudVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(kudVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(kudVar) != obj && atomicReferenceFieldUpdater.get(kudVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
