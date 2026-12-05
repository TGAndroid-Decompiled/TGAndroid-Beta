package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class ohf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, rof rofVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(rofVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(rofVar) != obj && atomicReferenceFieldUpdater.get(rofVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
