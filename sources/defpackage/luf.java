package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class luf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, zuf zufVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(zufVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(zufVar) != obj && atomicReferenceFieldUpdater.get(zufVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
