package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class qua implements yw5 {
    public final kp7 a = new kp7();
    public final xhd b = new xhd((byte) 7);
    public final fu8 c = new fu8(new hob(2, null), (byte) 10);

    public qua(String str) {
    }

    @Override
    public final Object a(ua3 ua3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override
    public final Object b(dz2 dz2Var) {
        return new Integer(((AtomicInteger) this.b.a).get());
    }

    @Override
    public final java.lang.Object c(defpackage.dv4 r7, defpackage.dz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qua.c(dv4, dz2):java.lang.Object");
    }

    @Override
    public final up4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.rv4 r6, defpackage.dz2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qua.e(rv4, dz2):java.lang.Object");
    }
}
