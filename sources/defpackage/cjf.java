package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class cjf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, skf skfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(skfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(skfVar) != obj && atomicReferenceFieldUpdater.get(skfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
