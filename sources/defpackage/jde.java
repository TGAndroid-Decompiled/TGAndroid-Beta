package defpackage;
public final class jde implements a23, b23 {
    public static final jde a = new Object();

    @Override
    public final Object fold(Object obj, k15 k15Var) {
        return k15Var.invoke(obj, this);
    }

    @Override
    public final a23 get(b23 b23Var) {
        return fmg.a(this, b23Var);
    }

    @Override
    public final c23 minusKey(b23 b23Var) {
        return fmg.b(this, b23Var);
    }

    @Override
    public final c23 plus(c23 c23Var) {
        return fmg.c(this, c23Var);
    }

    @Override
    public final b23 getKey() {
        return this;
    }
}
