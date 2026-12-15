package defpackage;
public final class ijc implements b03, c03 {
    public static final ijc a = new Object();

    @Override
    public final Object fold(Object obj, jw4 jw4Var) {
        return jw4Var.invoke(obj, this);
    }

    @Override
    public final b03 get(c03 c03Var) {
        return bpe.a(this, c03Var);
    }

    @Override
    public final d03 minusKey(c03 c03Var) {
        return bpe.b(this, c03Var);
    }

    @Override
    public final d03 plus(d03 d03Var) {
        return bpe.c(this, d03Var);
    }

    @Override
    public final c03 getKey() {
        return this;
    }
}
