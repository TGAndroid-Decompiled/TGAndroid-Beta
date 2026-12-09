package defpackage;
public final class phc implements rz2, sz2 {
    public static final phc a = new Object();

    @Override
    public final Object fold(Object obj, tv4 tv4Var) {
        return tv4Var.invoke(obj, this);
    }

    @Override
    public final rz2 get(sz2 sz2Var) {
        return xme.a(this, sz2Var);
    }

    @Override
    public final tz2 minusKey(sz2 sz2Var) {
        return xme.b(this, sz2Var);
    }

    @Override
    public final tz2 plus(tz2 tz2Var) {
        return xme.c(this, tz2Var);
    }

    @Override
    public final sz2 getKey() {
        return this;
    }
}
