package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class oif {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ekf ekfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ekfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ekfVar) != obj && atomicReferenceFieldUpdater.get(ekfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
