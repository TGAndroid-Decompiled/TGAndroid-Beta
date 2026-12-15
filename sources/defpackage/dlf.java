package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class dlf {
    public static pef a;

    public static synchronized sjf a(zif zifVar) {
        sjf sjfVar;
        synchronized (dlf.class) {
            pef pefVar = a;
            if (pefVar == null) {
                pefVar = new pef((byte) 2);
                a = pefVar;
            }
            sjfVar = (sjf) pefVar.c(zifVar);
        }
        return sjfVar;
    }

    public static boolean b(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, nrf nrfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(nrfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(nrfVar) != obj && atomicReferenceFieldUpdater.get(nrfVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static synchronized sjf c() {
        sjf a2;
        synchronized (dlf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
