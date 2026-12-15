package defpackage;
public abstract class an9 extends yg0 implements rw4 {
    public final byte a;

    public an9(int i, qz2 qz2Var) {
        super(qz2Var);
        if (qz2Var != null && qz2Var.getContext() != v54.a) {
            hi6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final d03 getContext() {
        return v54.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            sh9.a.getClass();
            return th9.a(this);
        }
        return super.toString();
    }
}
