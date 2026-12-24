package defpackage;
public final class rx3 implements k23 {
    public final k23 a;
    public final Throwable b;

    public rx3(k23 k23Var, Throwable th) {
        this.a = k23Var;
        this.b = th;
    }

    @Override
    public final Object fold(Object obj, q15 q15Var) {
        return this.a.fold(obj, q15Var);
    }

    @Override
    public final i23 get(j23 j23Var) {
        return this.a.get(j23Var);
    }

    @Override
    public final k23 minusKey(j23 j23Var) {
        return this.a.minusKey(j23Var);
    }

    @Override
    public final k23 plus(k23 k23Var) {
        return this.a.plus(k23Var);
    }
}
