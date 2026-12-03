package defpackage;
public final class ku2 extends x11 {
    public final v11 G;

    public ku2(int i, v11 v11Var) {
        super(i);
        this.G = v11Var;
        if (v11Var != v11.a) {
            if (i >= 1) {
                return;
            }
            bqa.h(ig4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = be9.a(x11.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(wy2 wy2Var, Object obj) {
        if (!(G(obj, true) instanceof ok1)) {
            return ffc.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.G == v11.b) {
            return true;
        }
        return false;
    }
}
