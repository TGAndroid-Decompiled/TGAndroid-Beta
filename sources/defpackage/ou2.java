package defpackage;
public final class ou2 extends s21 {
    public final q21 J;

    public ou2(int i, q21 q21Var) {
        super(i);
        this.J = q21Var;
        if (q21Var != q21.a) {
            if (i >= 1) {
                return;
            }
            t6a.o(rh4.p(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = xg9.a(s21.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ou2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(uy2 uy2Var, Object obj) {
        if (!(G(obj, true) instanceof cl1)) {
            return j4f.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.J == q21.b) {
            return true;
        }
        return false;
    }
}
