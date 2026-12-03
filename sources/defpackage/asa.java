package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class asa implements jv5 {
    public final zn7 a = new zn7();
    public final rfd b = new rfd((byte) 7);
    public final v59 c = new v59(new ulb(2, null), (byte) 6);

    public asa(String str) {
    }

    @Override
    public final Object a(na3 na3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override
    public final Object b(xy2 xy2Var) {
        return new Integer(((AtomicInteger) this.b.a).get());
    }

    @Override
    public final java.lang.Object c(defpackage.nu4 r7, defpackage.xy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.asa.c(nu4, xy2):java.lang.Object");
    }

    @Override
    public final gp4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.bv4 r6, defpackage.xy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.asa.e(bv4, xy2):java.lang.Object");
    }
}
