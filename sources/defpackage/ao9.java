package defpackage;
public abstract class ao9 extends oh0 implements vx4 {
    public final byte a;

    public ao9(int i, wy2 wy2Var) {
        super(wy2Var);
        if (wy2Var != null && wy2Var.getContext() != a64.a) {
            ej6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
        return a64.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            pi9.a.getClass();
            return qi9.a(this);
        }
        return super.toString();
    }
}
