package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class vef {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, dmf dmfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dmfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(dmfVar) != obj && atomicReferenceFieldUpdater.get(dmfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
