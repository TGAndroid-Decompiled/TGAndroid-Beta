package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class ala {
    public final s1c a;
    public final ja3 b;
    public final AtomicReference c;

    public ala(d03 d03Var, s1c s1cVar, ja3 ja3Var) {
        d03Var.getClass();
        s1cVar.getClass();
        ja3Var.getClass();
        this.a = s1cVar;
        this.b = ja3Var;
        this.c = new AtomicReference();
        i5e.b(lpe.a(d03Var), new yka(this, null, (byte) 0));
    }

    public final nia a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = d5e.a(new yka(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (nia) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (s1c.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.nia r5, defpackage.rz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ala.c(nia, rz2):java.lang.Object");
    }
}
