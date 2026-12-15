package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class dla {
    public final z1c a;
    public final ja3 b;
    public final AtomicReference c;

    public dla(d03 d03Var, z1c z1cVar, ja3 ja3Var) {
        d03Var.getClass();
        z1cVar.getClass();
        ja3Var.getClass();
        this.a = z1cVar;
        this.b = ja3Var;
        this.c = new AtomicReference();
        s5e.b(vpe.a(d03Var), new bla(this, null, (byte) 0));
    }

    public final qia a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = n5e.a(new bla(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (qia) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (z1c.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.qia r5, defpackage.rz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dla.c(qia, rz2):java.lang.Object");
    }
}
