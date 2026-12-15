package defpackage;
public final class ejc implements b03, c03 {
    public static final ejc a = new Object();

    @Override
    public final Object fold(Object obj, gw4 gw4Var) {
        return gw4Var.invoke(obj, this);
    }

    @Override
    public final b03 get(c03 c03Var) {
        return xoe.a(this, c03Var);
    }

    @Override
    public final d03 minusKey(c03 c03Var) {
        return xoe.b(this, c03Var);
    }

    @Override
    public final d03 plus(d03 d03Var) {
        return xoe.c(this, d03Var);
    }

    @Override
    public final c03 getKey() {
        return this;
    }
}
