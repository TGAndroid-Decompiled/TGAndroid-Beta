package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class iwa implements oy5 {
    public final tr7 a = new tr7();
    public final sw9 b = new sw9((byte) 7);
    public final xa8 c = new xa8(new lqb(2, null), (byte) 19);

    public iwa(String str) {
    }

    @Override
    public final Object a(oa3 oa3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override
    public final Object b(wy2 wy2Var) {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    @Override
    public final java.lang.Object c(defpackage.xw4 r7, defpackage.wy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iwa.c(xw4, wy2):java.lang.Object");
    }

    @Override
    public final fr4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.lx4 r6, defpackage.wy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iwa.e(lx4, wy2):java.lang.Object");
    }
}
