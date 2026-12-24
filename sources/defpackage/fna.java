package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class fna {
    public final q4c a;
    public final ea3 b;
    public final AtomicReference c;

    public fna(a03 a03Var, q4c q4cVar, ea3 ea3Var) {
        a03Var.getClass();
        q4cVar.getClass();
        ea3Var.getClass();
        this.a = q4cVar;
        this.b = ea3Var;
        this.c = new AtomicReference();
        y8e.b(use.a(a03Var), new dna(this, null, (byte) 0));
    }

    public final pka a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = s8e.a(new dna(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (pka) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (q4c.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.pka r5, defpackage.oz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fna.c(pka, oz2):java.lang.Object");
    }
}
