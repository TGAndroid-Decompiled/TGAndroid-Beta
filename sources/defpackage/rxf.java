package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class rxf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, y2g y2gVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(y2gVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(y2gVar) != obj && atomicReferenceFieldUpdater.get(y2gVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
