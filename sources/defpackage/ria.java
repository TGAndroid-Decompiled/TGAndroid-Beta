package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class ria {
    public final fzb a;
    public final n93 b;
    public final AtomicReference c;

    public ria(jz2 jz2Var, fzb fzbVar, n93 n93Var) {
        jz2Var.getClass();
        fzbVar.getClass();
        n93Var.getClass();
        this.a = fzbVar;
        this.b = n93Var;
        this.c = new AtomicReference();
        z2e.b(wme.a(jz2Var), new pia(this, null, (byte) 0));
    }

    public final fga a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = u2e.a(new pia(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (fga) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (fzb.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.fga r5, defpackage.xy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ria.c(fga, xy2):java.lang.Object");
    }
}
