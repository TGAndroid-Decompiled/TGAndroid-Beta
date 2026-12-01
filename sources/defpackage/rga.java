package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class rga {
    public final rwb a;
    public final u83 b;
    public final AtomicReference c;

    public rga(qy2 qy2Var, rwb rwbVar, u83 u83Var) {
        qy2Var.getClass();
        rwbVar.getClass();
        u83Var.getClass();
        this.a = rwbVar;
        this.b = u83Var;
        this.c = new AtomicReference();
        g0e.b(fke.a(qy2Var), new pga(this, null, (byte) 0));
    }

    public final fea a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = b0e.a(new pga(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (fea) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (rwb.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.fea r5, defpackage.ey2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rga.c(fea, ey2):java.lang.Object");
    }
}
