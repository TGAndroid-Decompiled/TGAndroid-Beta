package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class aef {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ggf ggfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ggfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ggfVar) != obj && atomicReferenceFieldUpdater.get(ggfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
