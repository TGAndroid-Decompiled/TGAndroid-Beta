package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class cja {
    public final mzb a;
    public final s93 b;
    public final AtomicReference c;

    public cja(oz2 oz2Var, mzb mzbVar, s93 s93Var) {
        oz2Var.getClass();
        mzbVar.getClass();
        s93Var.getClass();
        this.a = mzbVar;
        this.b = s93Var;
        this.c = new AtomicReference();
        e3e.b(cne.a(oz2Var), new aja(this, null, (byte) 0));
    }

    public final qga a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = z2e.a(new aja(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (qga) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (mzb.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.qga r5, defpackage.cz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cja.c(qga, cz2):java.lang.Object");
    }
}
