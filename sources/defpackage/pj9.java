package defpackage;
public abstract class pj9 extends ng0 implements jv4 {
    public final byte a;

    public pj9(int i, wy2 wy2Var) {
        super(wy2Var);
        if (wy2Var != null && wy2Var.getContext() != x44.a) {
            nf6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
            be9.a.getClass();
            return ce9.a(this);
        }
        return super.toString();
    }
}
