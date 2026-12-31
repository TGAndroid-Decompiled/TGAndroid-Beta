package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class nfa {
    public final qye a;
    public final a83 b;
    public final AtomicReference c;

    public nfa(ux2 ux2Var, qye qyeVar, a83 a83Var) {
        ux2Var.getClass();
        qyeVar.getClass();
        a83Var.getClass();
        this.a = qyeVar;
        this.b = a83Var;
        this.c = new AtomicReference();
        w4h.b(arh.a(ux2Var), new lfa(this, null, (byte) 0));
    }

    public final dda a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = v4h.a(new lfa(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (dda) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (qye.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.dda r5, defpackage.ix2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nfa.c(dda, ix2):java.lang.Object");
    }
}
