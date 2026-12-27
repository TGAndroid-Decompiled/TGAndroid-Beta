package defpackage;
public abstract class nv9 extends hi0 implements u15 {
    public final byte a;

    public nv9(int i, p13 p13Var) {
        super(p13Var);
        if (p13Var != null && p13Var.getContext() != p94.a) {
            po6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final c23 getContext() {
        return p94.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            cq9.a.getClass();
            return dq9.a(this);
        }
        return super.toString();
    }
}
