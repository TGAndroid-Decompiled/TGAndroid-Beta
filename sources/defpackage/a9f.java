package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class a9f {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, asd asdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(asdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(asdVar) != obj && atomicReferenceFieldUpdater.get(asdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
