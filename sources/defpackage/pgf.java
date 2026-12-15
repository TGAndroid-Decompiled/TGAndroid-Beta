package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class pgf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, izd izdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(izdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(izdVar) != obj && atomicReferenceFieldUpdater.get(izdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
