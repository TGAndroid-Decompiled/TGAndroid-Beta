package defpackage;
public final class pu2 extends d21 {
    public final b21 G;

    public pu2(int i, b21 b21Var) {
        super(i);
        this.G = b21Var;
        if (b21Var != b21.a) {
            if (i >= 1) {
                return;
            }
            dma.i(xg4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = rf9.a(d21.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(bz2 bz2Var, Object obj) {
        if (!(G(obj, true) instanceof uk1)) {
            return chc.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.G == b21.b) {
            return true;
        }
        return false;
    }
}
