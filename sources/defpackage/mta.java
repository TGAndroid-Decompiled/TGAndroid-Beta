package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class mta implements rv5 {
    public final ko7 a = new ko7();
    public final ghd b = new ghd((byte) 7);
    public final ct8 c = new ct8(new hnb(2, null), (byte) 10);

    public mta(String str) {
    }

    @Override
    public final Object a(ma3 ma3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override
    public final Object b(wy2 wy2Var) {
        return new Integer(((AtomicInteger) this.b.a).get());
    }

    @Override
    public final java.lang.Object c(defpackage.vu4 r7, defpackage.wy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mta.c(vu4, wy2):java.lang.Object");
    }

    @Override
    public final op4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.jv4 r6, defpackage.wy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mta.e(jv4, wy2):java.lang.Object");
    }
}
