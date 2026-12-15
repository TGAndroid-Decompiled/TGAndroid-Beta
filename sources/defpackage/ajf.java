package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class ajf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, qkf qkfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(qkfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(qkfVar) != obj && atomicReferenceFieldUpdater.get(qkfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
