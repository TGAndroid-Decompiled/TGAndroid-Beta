package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class dka {
    public final tme a;
    public final o93 b;
    public final AtomicReference c;

    public dka(hz2 hz2Var, tme tmeVar, o93 o93Var) {
        hz2Var.getClass();
        tmeVar.getClass();
        o93Var.getClass();
        this.a = tmeVar;
        this.b = o93Var;
        this.c = new AtomicReference();
        atg.b(bfh.a(hz2Var), new bka(this, null, (byte) 0));
    }

    public final rha a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = zsg.a(new bka(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (rha) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (tme.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.rha r5, defpackage.vy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dka.c(rha, vy2):java.lang.Object");
    }
}
