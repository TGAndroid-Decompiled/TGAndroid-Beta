package defpackage;
public abstract class blb extends ey2 implements qu4 {
    private final int arity;

    public blb(int i, dy2 dy2Var) {
        super(dy2Var);
        this.arity = i;
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        if (getCompletion() == null) {
            md9.a.getClass();
            return nd9.a(this);
        }
        return super.toString();
    }
}
