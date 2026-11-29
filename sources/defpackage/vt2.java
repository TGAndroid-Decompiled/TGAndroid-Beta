package defpackage;
public final class vt2 extends z11 {
    public final x11 G;

    public vt2(int i, x11 x11Var) {
        super(i);
        this.G = x11Var;
        if (x11Var != x11.a) {
            if (i >= 1) {
                return;
            }
            vpa.c(te4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = kb9.a(z11.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vt2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(fy2 fy2Var, Object obj) {
        if (!(G(obj, true) instanceof nk1)) {
            return icc.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.G == x11.b) {
            return true;
        }
        return false;
    }
}
