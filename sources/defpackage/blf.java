package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class blf {
    public static nef a;

    public static synchronized qjf a(xif xifVar) {
        qjf qjfVar;
        synchronized (blf.class) {
            nef nefVar = a;
            if (nefVar == null) {
                nefVar = new nef((byte) 2);
                a = nefVar;
            }
            qjfVar = (qjf) nefVar.c(xifVar);
        }
        return qjfVar;
    }

    public static boolean b(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, lrf lrfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(lrfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(lrfVar) != obj && atomicReferenceFieldUpdater.get(lrfVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static synchronized qjf c() {
        qjf a2;
        synchronized (blf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
