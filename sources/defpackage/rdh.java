package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class rdh {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, zvf zvfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(zvfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(zvfVar) != obj && atomicReferenceFieldUpdater.get(zvfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
