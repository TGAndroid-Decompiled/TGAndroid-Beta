package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class kha {
    public final oxb a;
    public final o93 b;
    public final AtomicReference c;

    public kha(kz2 kz2Var, oxb oxbVar, o93 o93Var) {
        kz2Var.getClass();
        oxbVar.getClass();
        o93Var.getClass();
        this.a = oxbVar;
        this.b = o93Var;
        this.c = new AtomicReference();
        j1e.b(hle.a(kz2Var), new iha(this, null, (byte) 0));
    }

    public final yea a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = e1e.a(new iha(this, null, (byte) 1));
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
            if (oxb.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.yea r5, defpackage.yy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kha.c(yea, yy2):java.lang.Object");
    }
}
