package defpackage;
public final class lu2 extends y11 {
    public final w11 G;

    public lu2(int i, w11 w11Var) {
        super(i);
        this.G = w11Var;
        if (w11Var != w11.a) {
            if (i >= 1) {
                return;
            }
            rla.j(tg4.o(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = hf9.a(y11.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(wy2 wy2Var, Object obj) {
        if (!(G(obj, true) instanceof ok1)) {
            return vgc.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.G == w11.b) {
            return true;
        }
        return false;
    }
}
