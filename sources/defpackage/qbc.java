package defpackage;
public final class qbc implements tx2, ux2 {
    public static final qbc a = new Object();

    @Override
    public final Object fold(Object obj, ft4 ft4Var) {
        return ft4Var.invoke(obj, this);
    }

    @Override
    public final tx2 get(ux2 ux2Var) {
        return x1e.a(this, ux2Var);
    }

    @Override
    public final vx2 minusKey(ux2 ux2Var) {
        return x1e.b(this, ux2Var);
    }

    @Override
    public final vx2 plus(vx2 vx2Var) {
        return x1e.c(this, vx2Var);
    }

    @Override
    public final ux2 getKey() {
        return this;
    }
}
