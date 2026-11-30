package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class qfa {
    public final pvb a;
    public final a83 b;
    public final AtomicReference c;

    public qfa(xx2 xx2Var, pvb pvbVar, a83 a83Var) {
        xx2Var.getClass();
        pvbVar.getClass();
        a83Var.getClass();
        this.a = pvbVar;
        this.b = a83Var;
        this.c = new AtomicReference();
        czd.b(yie.a(xx2Var), new ofa(this, null, (byte) 0));
    }

    public final eda a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = bzd.a(new ofa(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (eda) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (pvb.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.eda r5, defpackage.lx2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfa.c(eda, lx2):java.lang.Object");
    }
}
