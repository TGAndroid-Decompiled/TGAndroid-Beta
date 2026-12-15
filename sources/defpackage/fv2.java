package defpackage;
public final class fv2 extends i21 {
    public final g21 G;

    public fv2(int i, g21 g21Var) {
        super(i);
        this.G = g21Var;
        if (g21Var != g21.a) {
            if (i >= 1) {
                return;
            }
            jja.j(io4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = rh9.a(i21.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fv2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(qz2 qz2Var, Object obj) {
        if (!(G(obj, true) instanceof zk1)) {
            return mjc.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.G == g21.b) {
            return true;
        }
        return false;
    }
}
