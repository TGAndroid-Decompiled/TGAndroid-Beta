package defpackage;
public abstract class hm9 extends oh0 implements ux4 {
    public final byte a;

    public hm9(int i, uy2 uy2Var) {
        super(uy2Var);
        if (uy2Var != null && uy2Var.getContext() != z54.a) {
            ji6.l("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final hz2 getContext() {
        return z54.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            xg9.a.getClass();
            return yg9.a(this);
        }
        return super.toString();
    }
}
