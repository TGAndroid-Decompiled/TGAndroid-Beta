package defpackage;
public final class mx2 extends y31 {
    public final w31 J;

    public mx2(int i, w31 w31Var) {
        super(i);
        this.J = w31Var;
        if (w31Var != w31.a) {
            if (i >= 1) {
                return;
            }
            wfa.n(pl4.p(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = ip9.a(y31.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mx2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(v13 v13Var, Object obj) {
        if (!(G(obj, true) instanceof rm1)) {
            return etc.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.J == w31.b) {
            return true;
        }
        return false;
    }
}
