package defpackage;
public final class dv2 extends f21 {
    public final d21 G;

    public dv2(int i, d21 d21Var) {
        super(i);
        this.G = d21Var;
        if (d21Var != d21.a) {
            if (i >= 1) {
                return;
            }
            ila.j(ho4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = pj9.a(f21.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(nz2 nz2Var, Object obj) {
        if (!(G(obj, true) instanceof wk1)) {
            return emc.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.G == d21.b) {
            return true;
        }
        return false;
    }
}
