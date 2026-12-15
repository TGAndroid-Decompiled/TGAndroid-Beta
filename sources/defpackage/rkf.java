package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class rkf {
    public static def a;

    public static synchronized gjf a(nif nifVar) {
        gjf gjfVar;
        synchronized (rkf.class) {
            def defVar = a;
            if (defVar == null) {
                defVar = new def((byte) 2);
                a = defVar;
            }
            gjfVar = (gjf) defVar.c(nifVar);
        }
        return gjfVar;
    }

    public static boolean b(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, brf brfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(brfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(brfVar) != obj && atomicReferenceFieldUpdater.get(brfVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static synchronized gjf c() {
        gjf a2;
        synchronized (rkf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
