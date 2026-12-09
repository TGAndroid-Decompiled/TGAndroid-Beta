package defpackage;
public abstract class bm9 extends yg0 implements dw4 {
    public final byte a;

    public bm9(int i, gz2 gz2Var) {
        super(gz2Var);
        if (gz2Var != null && gz2Var.getContext() != g54.a) {
            jh6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final tz2 getContext() {
        return g54.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            vg9.a.getClass();
            return wg9.a(this);
        }
        return super.toString();
    }
}
