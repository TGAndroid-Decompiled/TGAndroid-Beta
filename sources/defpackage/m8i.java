package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class m8i {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, a7i a7iVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(a7iVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(a7iVar) != obj && atomicReferenceFieldUpdater.get(a7iVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
