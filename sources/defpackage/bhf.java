package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class bhf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, uzd uzdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(uzdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(uzdVar) != obj && atomicReferenceFieldUpdater.get(uzdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
