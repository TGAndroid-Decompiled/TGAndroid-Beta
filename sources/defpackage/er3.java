package defpackage;
public final class er3 implements vx2 {
    public final vx2 a;
    public final Throwable b;

    public er3(vx2 vx2Var, Throwable th) {
        this.a = vx2Var;
        this.b = th;
    }

    @Override
    public final Object fold(Object obj, ft4 ft4Var) {
        return this.a.fold(obj, ft4Var);
    }

    @Override
    public final tx2 get(ux2 ux2Var) {
        return this.a.get(ux2Var);
    }

    @Override
    public final vx2 minusKey(ux2 ux2Var) {
        return this.a.minusKey(ux2Var);
    }

    @Override
    public final vx2 plus(vx2 vx2Var) {
        return this.a.plus(vx2Var);
    }
}
