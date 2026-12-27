package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class p5b implements b46 {
    public final sx7 a = new sx7();
    public final mgf b = new mgf((byte) 7);
    public final zl8 c = new zl8(new b0c(2, null), (byte) 16);

    public p5b(String str) {
    }

    @Override
    public final Object a(kd3 kd3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override
    public final Object b(p13 p13Var) {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    @Override
    public final java.lang.Object c(defpackage.w05 r7, defpackage.p13 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p5b.c(w05, p13):java.lang.Object");
    }

    @Override
    public final cv4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.k15 r6, defpackage.p13 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p5b.e(k15, p13):java.lang.Object");
    }
}
