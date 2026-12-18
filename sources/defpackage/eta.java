package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class eta {
    public final lac a;
    public final pb3 b;
    public final AtomicReference c;

    public eta(i13 i13Var, lac lacVar, pb3 pb3Var) {
        i13Var.getClass();
        lacVar.getClass();
        pb3Var.getClass();
        this.a = lacVar;
        this.b = pb3Var;
        this.c = new AtomicReference();
        lge.b(h1f.a(i13Var), new cta(this, null, (byte) 0));
    }

    public final qqa a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = ige.a(new cta(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (qqa) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (lac.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.qqa r5, defpackage.w03 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eta.c(qqa, w03):java.lang.Object");
    }
}
