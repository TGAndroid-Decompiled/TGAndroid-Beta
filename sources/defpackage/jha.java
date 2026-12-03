package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class jha {
    public final oxb a;
    public final n93 b;
    public final AtomicReference c;

    public jha(jz2 jz2Var, oxb oxbVar, n93 n93Var) {
        jz2Var.getClass();
        oxbVar.getClass();
        n93Var.getClass();
        this.a = oxbVar;
        this.b = n93Var;
        this.c = new AtomicReference();
        j1e.b(hle.a(jz2Var), new hha(this, null, (byte) 0));
    }

    public final xea a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = e1e.a(new hha(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (xea) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (oxb.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.xea r5, defpackage.xy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jha.c(xea, xy2):java.lang.Object");
    }
}
