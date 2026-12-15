package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class flf {
    public static ref a;

    public static synchronized ujf a(bjf bjfVar) {
        ujf ujfVar;
        synchronized (flf.class) {
            ref refVar = a;
            if (refVar == null) {
                refVar = new ref((byte) 2);
                a = refVar;
            }
            ujfVar = (ujf) refVar.c(bjfVar);
        }
        return ujfVar;
    }

    public static boolean b(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, prf prfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(prfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(prfVar) != obj && atomicReferenceFieldUpdater.get(prfVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static synchronized ujf c() {
        ujf a2;
        synchronized (flf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
