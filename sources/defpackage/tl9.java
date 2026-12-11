package defpackage;
public abstract class tl9 extends yg0 implements bw4 {
    public final byte a;

    public tl9(int i, dz2 dz2Var) {
        super(dz2Var);
        if (dz2Var != null && dz2Var.getContext() != e54.a) {
            ih6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final qz2 getContext() {
        return e54.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            mg9.a.getClass();
            return ng9.a(this);
        }
        return super.toString();
    }
}
