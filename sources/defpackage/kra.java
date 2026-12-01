package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class kra implements nu5 {
    public final jn7 a = new jn7();
    public final sed b = new sed((byte) 7);
    public final ru8 c = new ru8(new blb(2, null), (byte) 9);

    public kra(String str) {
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
    public final java.lang.Object c(defpackage.st4 r7, defpackage.dy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kra.c(st4, dy2):java.lang.Object");
    }

    @Override
    public final lo4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.gu4 r6, defpackage.dy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kra.e(gu4, dy2):java.lang.Object");
    }
}
