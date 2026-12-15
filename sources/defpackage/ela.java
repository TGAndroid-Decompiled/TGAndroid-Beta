package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class ela {
    public final b2c a;
    public final ja3 b;
    public final AtomicReference c;

    public ela(d03 d03Var, b2c b2cVar, ja3 ja3Var) {
        d03Var.getClass();
        b2cVar.getClass();
        ja3Var.getClass();
        this.a = b2cVar;
        this.b = ja3Var;
        this.c = new AtomicReference();
        u5e.b(xpe.a(d03Var), new cla(this, null, (byte) 0));
    }

    public final ria a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = p5e.a(new cla(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (ria) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (b2c.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.ria r5, defpackage.rz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ela.c(ria, rz2):java.lang.Object");
    }
}
