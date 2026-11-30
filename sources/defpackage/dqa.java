package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class dqa implements qt5 {
    public final jm7 a = new jm7();
    public final pdd b = new pdd((byte) 7);
    public final d39 c = new d39(new vjb(2, null), (byte) 7);

    public dqa(String str) {
    }

    @Override
    public final Object a(z83 z83Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override
    public final Object b(kx2 kx2Var) {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    @Override
    public final java.lang.Object c(defpackage.ws4 r7, defpackage.kx2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dqa.c(ws4, kx2):java.lang.Object");
    }

    @Override
    public final on4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.kt4 r6, defpackage.kx2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dqa.e(kt4, kx2):java.lang.Object");
    }
}
