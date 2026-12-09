package defpackage;

import sun.misc.Unsafe;
public abstract class hjf {
    public static tcf a;

    public static synchronized whf a(dhf dhfVar) {
        whf whfVar;
        synchronized (hjf.class) {
            tcf tcfVar = a;
            if (tcfVar == null) {
                tcfVar = new tcf((byte) 2);
                a = tcfVar;
            }
            whfVar = (whf) tcfVar.c(dhfVar);
        }
        return whfVar;
    }

    public static boolean b(Unsafe unsafe, qpf qpfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(qpfVar, j, obj, obj2)) {
            if (unsafe.getObject(qpfVar, j) != obj && unsafe.getObject(qpfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }

    public static synchronized whf c() {
        whf a2;
        synchronized (hjf.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
