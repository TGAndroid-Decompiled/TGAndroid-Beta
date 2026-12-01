package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class jra implements ou5 {
    public final jn7 a = new jn7();
    public final red b = new red((byte) 7);
    public final qu8 c = new qu8(new alb(2, null), (byte) 9);

    public jra(String str) {
    }

    @Override
    public final Object a(t93 t93Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override
    public final Object b(dy2 dy2Var) {
        return new Integer(((AtomicInteger) this.b.a).get());
    }

    @Override
    public final java.lang.Object c(defpackage.tt4 r7, defpackage.dy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jra.c(tt4, dy2):java.lang.Object");
    }

    @Override
    public final mo4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.hu4 r6, defpackage.dy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jra.e(hu4, dy2):java.lang.Object");
    }
}
