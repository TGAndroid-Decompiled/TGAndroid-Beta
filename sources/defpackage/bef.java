package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class bef {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, hgf hgfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(hgfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(hgfVar) != obj && atomicReferenceFieldUpdater.get(hgfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
