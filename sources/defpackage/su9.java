package defpackage;
public abstract class su9 extends ki0 implements y15 {
    public final byte a;

    public su9(int i, v13 v13Var) {
        super(v13Var);
        if (v13Var != null && v13Var.getContext() != t94.a) {
            to6.k("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final i23 getContext() {
        return t94.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            ip9.a.getClass();
            return jp9.a(this);
        }
        return super.toString();
    }
}
