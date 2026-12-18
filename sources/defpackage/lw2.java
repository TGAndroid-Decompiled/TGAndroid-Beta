package defpackage;
public final class lw2 extends a31 {
    public final y21 J;

    public lw2(int i, y21 y21Var) {
        super(i);
        this.J = y21Var;
        if (y21Var != y21.a) {
            if (i >= 1) {
                return;
            }
            ffa.l(nk4.p(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = po9.a(a31.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(v03 v03Var, Object obj) {
        if (!(G(obj, true) instanceof vl1)) {
            return fsc.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.J == y21.b) {
            return true;
        }
        return false;
    }
}
