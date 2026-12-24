package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class emf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, aof aofVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(aofVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(aofVar) != obj && atomicReferenceFieldUpdater.get(aofVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
