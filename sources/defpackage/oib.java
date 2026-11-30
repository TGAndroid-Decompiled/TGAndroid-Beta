package defpackage;
public abstract class oib extends jx2 implements pt4 {
    private final int arity;

    public oib(int i, ix2 ix2Var) {
        super(ix2Var);
        this.arity = i;
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        if (getCompletion() == null) {
            ab9.a.getClass();
            return bb9.a(this);
        }
        return super.toString();
    }
}
