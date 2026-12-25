package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class vta {
    public final cbc a;
    public final rc3 b;
    public final AtomicReference c;

    public vta(i23 i23Var, cbc cbcVar, rc3 rc3Var) {
        i23Var.getClass();
        cbcVar.getClass();
        rc3Var.getClass();
        this.a = cbcVar;
        this.b = rc3Var;
        this.c = new AtomicReference();
        the.b(q2f.a(i23Var), new tta(this, null, (byte) 0));
    }

    public final hra a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = she.a(new tta(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (hra) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (cbc.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.hra r5, defpackage.w13 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vta.c(hra, w13):java.lang.Object");
    }
}
