package defpackage;
public abstract class qj9 extends ng0 implements kv4 {
    public final byte a;

    public qj9(int i, wy2 wy2Var) {
        super(wy2Var);
        if (wy2Var != null && wy2Var.getContext() != x44.a) {
            of6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final jz2 getContext() {
        return x44.a;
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
