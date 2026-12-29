package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class eci {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, tai taiVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(taiVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(taiVar) != obj && atomicReferenceFieldUpdater.get(taiVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
