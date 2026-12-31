package defpackage;
public abstract class ajb extends ix2 implements fv4 {
    private final int arity;

    public ajb(int i, hx2 hx2Var) {
        super(hx2Var);
        this.arity = i;
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        if (getCompletion() == null) {
            fd9.a.getClass();
            return gd9.a(this);
        }
        return super.toString();
    }
}
