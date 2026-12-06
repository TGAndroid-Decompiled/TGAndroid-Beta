package defpackage;
public abstract class pnb extends cz2 implements yv4 {
    private final int arity;

    public pnb(int i, bz2 bz2Var) {
        super(bz2Var);
        this.arity = i;
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        if (getCompletion() == null) {
            rf9.a.getClass();
            return sf9.a(this);
        }
        return super.toString();
    }
}
