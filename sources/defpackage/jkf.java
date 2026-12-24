package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class jkf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, g3e g3eVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(g3eVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(g3eVar) != obj && atomicReferenceFieldUpdater.get(g3eVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
