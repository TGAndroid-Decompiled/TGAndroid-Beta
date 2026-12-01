package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class uef {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, cmf cmfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(cmfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(cmfVar) != obj && atomicReferenceFieldUpdater.get(cmfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
