package defpackage;
public abstract class aj9 extends ag0 implements qu4 {
    public final byte a;

    public aj9(int i, dy2 dy2Var) {
        super(dy2Var);
        if (dy2Var != null && dy2Var.getContext() != c44.a) {
            te6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final qy2 getContext() {
        return c44.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            md9.a.getClass();
            return nd9.a(this);
        }
        return super.toString();
    }
}
