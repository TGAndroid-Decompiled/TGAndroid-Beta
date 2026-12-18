package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class a4b implements c36 {
    public final lw7 a = new lw7();
    public final sud b = new sud((byte) 7);
    public final d99 c = new d99(new gyb(2, null), (byte) 8);

    public a4b(String str) {
    }

    @Override
    public final Object a(oc3 oc3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override
    public final Object b(v03 v03Var) {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    @Override
    public final java.lang.Object c(defpackage.xz4 r7, defpackage.v03 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a4b.c(xz4, v03):java.lang.Object");
    }

    @Override
    public final du4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.l05 r6, defpackage.v03 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a4b.e(l05, v03):java.lang.Object");
    }
}
