package defpackage;
public abstract class tlb extends xy2 implements jv4 {
    private final int arity;

    public tlb(int i, wy2 wy2Var) {
        super(wy2Var);
        this.arity = i;
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        if (getCompletion() == null) {
            be9.a.getClass();
            return ce9.a(this);
        }
        return super.toString();
    }
}
