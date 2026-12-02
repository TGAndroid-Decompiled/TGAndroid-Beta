package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class asa implements iv5 {
    public final zn7 a = new zn7();
    public final sfd b = new sfd((byte) 7);
    public final v59 c = new v59(new ulb(2, null), (byte) 6);

    public asa(String str) {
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
    public final java.lang.Object c(defpackage.mu4 r7, defpackage.wy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.asa.c(mu4, wy2):java.lang.Object");
    }

    @Override
    public final fp4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.av4 r6, defpackage.wy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.asa.e(av4, wy2):java.lang.Object");
    }
}
