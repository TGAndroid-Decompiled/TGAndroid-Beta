package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class kha {
    public final pxb a;
    public final n93 b;
    public final AtomicReference c;

    public kha(jz2 jz2Var, pxb pxbVar, n93 n93Var) {
        jz2Var.getClass();
        pxbVar.getClass();
        n93Var.getClass();
        this.a = pxbVar;
        this.b = n93Var;
        this.c = new AtomicReference();
        k1e.b(ile.a(jz2Var), new iha(this, null, (byte) 0));
    }

    public final yea a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = f1e.a(new iha(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (yea) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (pxb.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.yea r5, defpackage.xy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kha.c(yea, xy2):java.lang.Object");
    }
}
