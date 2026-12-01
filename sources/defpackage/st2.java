package defpackage;
public final class st2 extends l11 {
    public final j11 G;

    public st2(int i, j11 j11Var) {
        super(i);
        this.G = j11Var;
        if (j11Var != j11.a) {
            if (i >= 1) {
                return;
            }
            ska.i(nf4.o(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = id9.a(l11.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(dy2 dy2Var, Object obj) {
        if (!(G(obj, true) instanceof bk1)) {
            return gec.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.G == j11.b) {
            return true;
        }
        return false;
    }
}
