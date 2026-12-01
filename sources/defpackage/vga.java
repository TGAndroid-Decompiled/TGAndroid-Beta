package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class vga {
    public final wwb a;
    public final u83 b;
    public final AtomicReference c;

    public vga(qy2 qy2Var, wwb wwbVar, u83 u83Var) {
        qy2Var.getClass();
        wwbVar.getClass();
        u83Var.getClass();
        this.a = wwbVar;
        this.b = u83Var;
        this.c = new AtomicReference();
        k0e.b(jke.a(qy2Var), new tga(this, null, (byte) 0));
    }

    public final jea a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = f0e.a(new tga(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (jea) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (wwb.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.jea r5, defpackage.ey2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vga.c(jea, ey2):java.lang.Object");
    }
}
