package defpackage;
public final class hr3 implements xx2 {
    public final xx2 a;
    public final Throwable b;

    public hr3(xx2 xx2Var, Throwable th) {
        this.a = xx2Var;
        this.b = th;
    }

    @Override
    public final Object fold(Object obj, kt4 kt4Var) {
        return this.a.fold(obj, kt4Var);
    }

    @Override
    public final vx2 get(wx2 wx2Var) {
        return this.a.get(wx2Var);
    }

    @Override
    public final xx2 minusKey(wx2 wx2Var) {
        return this.a.minusKey(wx2Var);
    }

    @Override
    public final xx2 plus(xx2 xx2Var) {
        return this.a.plus(xx2Var);
    }
}
