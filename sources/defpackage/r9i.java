package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class r9i {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, vdi vdiVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(vdiVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(vdiVar) != obj && atomicReferenceFieldUpdater.get(vdiVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
