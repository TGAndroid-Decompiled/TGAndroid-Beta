package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class o8f {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ord ordVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ordVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ordVar) != obj && atomicReferenceFieldUpdater.get(ordVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
