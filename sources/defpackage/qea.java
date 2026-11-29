package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class qea {
    public final uub a;
    public final w83 b;
    public final AtomicReference c;

    public qea(sy2 sy2Var, uub uubVar, w83 w83Var) {
        sy2Var.getClass();
        uubVar.getClass();
        w83Var.getClass();
        this.a = uubVar;
        this.b = w83Var;
        this.c = new AtomicReference();
        vxd.b(nhe.a(sy2Var), new oea(this, null, (byte) 0));
    }

    public final eca a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = pxd.a(new oea(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (eca) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (uub.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.eca r5, defpackage.gy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qea.c(eca, gy2):java.lang.Object");
    }
}
