package defpackage;
public abstract class ni9 extends ih0 implements fv4 {
    public final byte a;

    public ni9(int i, hx2 hx2Var) {
        super(hx2Var);
        if (hx2Var != null && hx2Var.getContext() != c44.a) {
            qf6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final ux2 getContext() {
        return c44.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            fd9.a.getClass();
            return gd9.a(this);
        }
        return super.toString();
    }
}
