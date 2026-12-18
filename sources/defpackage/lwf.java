package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class lwf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, v1g v1gVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(v1gVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(v1gVar) != obj && atomicReferenceFieldUpdater.get(v1gVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
