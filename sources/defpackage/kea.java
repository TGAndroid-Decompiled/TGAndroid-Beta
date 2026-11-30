package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class kea {
    public final iub a;
    public final x73 b;
    public final AtomicReference c;

    public kea(vx2 vx2Var, iub iubVar, x73 x73Var) {
        vx2Var.getClass();
        iubVar.getClass();
        x73Var.getClass();
        this.a = iubVar;
        this.b = x73Var;
        this.c = new AtomicReference();
        cxd.b(uge.a(vx2Var), new iea(this, null, (byte) 0));
    }

    public final yba a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = vwd.a(new iea(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (yba) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (iub.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.yba r5, defpackage.jx2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kea.c(yba, jx2):java.lang.Object");
    }
}
