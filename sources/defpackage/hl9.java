package defpackage;
public abstract class hl9 extends tg0 implements yv4 {
    public final byte a;

    public hl9(int i, bz2 bz2Var) {
        super(bz2Var);
        if (bz2Var != null && bz2Var.getContext() != c54.a) {
            eg6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final oz2 getContext() {
        return c54.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            rf9.a.getClass();
            return sf9.a(this);
        }
        return super.toString();
    }
}
