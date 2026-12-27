package defpackage;
public final class gx2 extends u31 {
    public final s31 J;

    public gx2(int i, s31 s31Var) {
        super(i);
        this.J = s31Var;
        if (s31Var != s31.a) {
            if (i >= 1) {
                return;
            }
            oga.p(kl4.p(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = cq9.a(u31.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(p13 p13Var, Object obj) {
        if (!(G(obj, true) instanceof nm1)) {
            return rde.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.J == s31.b) {
            return true;
        }
        return false;
    }
}
