package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class jbf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, hud hudVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(hudVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(hudVar) != obj && atomicReferenceFieldUpdater.get(hudVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
