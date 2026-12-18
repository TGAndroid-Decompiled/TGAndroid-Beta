package defpackage;
public abstract class bu9 extends jh0 implements v05 {
    public final byte a;

    public bu9(int i, v03 v03Var) {
        super(v03Var);
        if (v03Var != null && v03Var.getContext() != o84.a) {
            nn6.k("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final i13 getContext() {
        return o84.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            po9.a.getClass();
            return qo9.a(this);
        }
        return super.toString();
    }
}
