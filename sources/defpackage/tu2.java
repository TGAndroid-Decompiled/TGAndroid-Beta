package defpackage;
public final class tu2 extends i21 {
    public final g21 G;

    public tu2(int i, g21 g21Var) {
        super(i);
        this.G = g21Var;
        if (g21Var != g21.a) {
            if (i >= 1) {
                return;
            }
            sma.i(ah4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = mg9.a(i21.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tu2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(dz2 dz2Var, Object obj) {
        if (!(G(obj, true) instanceof wk1)) {
            return mhc.a;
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
