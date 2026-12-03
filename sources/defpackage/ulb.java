package defpackage;
public abstract class ulb extends yy2 implements lv4 {
    private final int arity;

    public ulb(int i, xy2 xy2Var) {
        super(xy2Var);
        this.arity = i;
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        if (getCompletion() == null) {
            ce9.a.getClass();
            return de9.a(this);
        }
        return super.toString();
    }
}
