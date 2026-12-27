package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class nua {
    public final rvd a;
    public final lc3 b;
    public final AtomicReference c;

    public nua(c23 c23Var, rvd rvdVar, lc3 lc3Var) {
        c23Var.getClass();
        rvdVar.getClass();
        lc3Var.getClass();
        this.a = rvdVar;
        this.b = lc3Var;
        this.c = new AtomicReference();
        i2g.b(fng.a(c23Var), new lua(this, null, (byte) 0));
    }

    public final zra a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = h2g.a(new lua(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (zra) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (rvd.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.zra r5, defpackage.q13 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nua.c(zra, q13):java.lang.Object");
    }
}
