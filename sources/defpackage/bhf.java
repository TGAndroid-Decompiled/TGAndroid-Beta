package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class bhf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, uif uifVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(uifVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(uifVar) != obj && atomicReferenceFieldUpdater.get(uifVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
