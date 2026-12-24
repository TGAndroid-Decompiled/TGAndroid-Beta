package defpackage;
public final class ox2 extends a41 {
    public final y31 J;

    public ox2(int i, y31 y31Var) {
        super(i);
        this.J = y31Var;
        if (y31Var != y31.a) {
            if (i >= 1) {
                return;
            }
            vga.n(rl4.p(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = iq9.a(a41.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ox2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(x13 x13Var, Object obj) {
        if (!(G(obj, true) instanceof tm1)) {
            return nuc.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.J == y31.b) {
            return true;
        }
        return false;
    }
}
