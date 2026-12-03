package defpackage;
public abstract class qj9 extends og0 implements lv4 {
    public final byte a;

    public qj9(int i, xy2 xy2Var) {
        super(xy2Var);
        if (xy2Var != null && xy2Var.getContext() != y44.a) {
            pf6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        } else {
            this.a = i;
        }
    }

    @Override
    public final int getArity() {
        return this.a;
    }

    @Override
    public final kz2 getContext() {
        return y44.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            ce9.a.getClass();
            return de9.a(this);
        }
        return super.toString();
    }
}
