package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class emi {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, api apiVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(apiVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(apiVar) != obj && atomicReferenceFieldUpdater.get(apiVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
