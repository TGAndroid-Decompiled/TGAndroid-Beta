package defpackage;
public abstract class pg9 extends qf0 implements pt4 {
    public final byte a;

    public pg9(int i, ix2 ix2Var) {
        super(ix2Var);
        if (ix2Var != null && ix2Var.getContext() != d34.a) {
            kr5.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final vx2 getContext() {
        return d34.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            ab9.a.getClass();
            return bb9.a(this);
        }
        return super.toString();
    }
}
