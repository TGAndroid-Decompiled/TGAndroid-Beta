package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class rvf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, dwf dwfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dwfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(dwfVar) != obj && atomicReferenceFieldUpdater.get(dwfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
