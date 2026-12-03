package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class mcf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, jvd jvdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(jvdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(jvdVar) != obj && atomicReferenceFieldUpdater.get(jvdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
