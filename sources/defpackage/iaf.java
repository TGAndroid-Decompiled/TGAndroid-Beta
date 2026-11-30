package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class iaf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gtd gtdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(gtdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(gtdVar) != obj && atomicReferenceFieldUpdater.get(gtdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
