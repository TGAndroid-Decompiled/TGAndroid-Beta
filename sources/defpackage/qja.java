package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class qja {
    public final b0c a;
    public final v93 b;
    public final AtomicReference c;

    public qja(qz2 qz2Var, b0c b0cVar, v93 v93Var) {
        qz2Var.getClass();
        b0cVar.getClass();
        v93Var.getClass();
        this.a = b0cVar;
        this.b = v93Var;
        this.c = new AtomicReference();
        q3e.b(nne.a(qz2Var), new oja(this, null, (byte) 0));
    }

    public final dha a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = l3e.a(new oja(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (dha) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (b0c.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.dha r5, defpackage.ez2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qja.c(dha, ez2):java.lang.Object");
    }
}
