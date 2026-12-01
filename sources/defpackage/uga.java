package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class uga {
    public final uwb a;
    public final u83 b;
    public final AtomicReference c;

    public uga(qy2 qy2Var, uwb uwbVar, u83 u83Var) {
        qy2Var.getClass();
        uwbVar.getClass();
        u83Var.getClass();
        this.a = uwbVar;
        this.b = u83Var;
        this.c = new AtomicReference();
        j0e.b(ike.a(qy2Var), new sga(this, null, (byte) 0));
    }

    public final iea a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = e0e.a(new sga(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (iea) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (uwb.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.iea r5, defpackage.ey2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uga.c(iea, ey2):java.lang.Object");
    }
}
