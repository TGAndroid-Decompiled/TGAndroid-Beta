package defpackage;
public final class pu2 extends t21 {
    public final r21 J;

    public pu2(int i, r21 r21Var) {
        super(i);
        this.J = r21Var;
        if (r21Var != r21.a) {
            if (i >= 1) {
                return;
            }
            xha.n(sh4.p(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = pi9.a(t21.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(wy2 wy2Var, Object obj) {
        if (!(G(obj, true) instanceof dl1)) {
            return a8f.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.J == r21.b) {
            return true;
        }
        return false;
    }
}
