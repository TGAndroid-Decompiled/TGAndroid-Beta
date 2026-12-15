package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class gla {
    public final d2c a;
    public final ja3 b;
    public final AtomicReference c;

    public gla(d03 d03Var, d2c d2cVar, ja3 ja3Var) {
        d03Var.getClass();
        d2cVar.getClass();
        ja3Var.getClass();
        this.a = d2cVar;
        this.b = ja3Var;
        this.c = new AtomicReference();
        w5e.b(zpe.a(d03Var), new ela(this, null, (byte) 0));
    }

    public final tia a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = r5e.a(new ela(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (tia) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (d2c.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.tia r5, defpackage.rz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gla.c(tia, rz2):java.lang.Object");
    }
}
