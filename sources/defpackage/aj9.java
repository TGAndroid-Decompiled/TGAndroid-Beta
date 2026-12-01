package defpackage;
public abstract class aj9 extends ag0 implements ru4 {
    public final byte a;

    public aj9(int i, dy2 dy2Var) {
        super(dy2Var);
        if (dy2Var != null && dy2Var.getContext() != d44.a) {
            ue6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
        return d44.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            ld9.a.getClass();
            return md9.a(this);
        }
        return super.toString();
    }
}
