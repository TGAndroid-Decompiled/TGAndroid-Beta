package defpackage;
public abstract class sv9 extends ki0 implements a25 {
    public final byte a;

    public sv9(int i, x13 x13Var) {
        super(x13Var);
        if (x13Var != null && x13Var.getContext() != v94.a) {
            wo6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final k23 getContext() {
        return v94.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            iq9.a.getClass();
            return jq9.a(this);
        }
        return super.toString();
    }
}
