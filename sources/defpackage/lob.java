package defpackage;
public abstract class lob extends hz2 implements dw4 {
    private final int arity;

    public lob(int i, gz2 gz2Var) {
        super(gz2Var);
        this.arity = i;
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        if (getCompletion() == null) {
            vg9.a.getClass();
            return wg9.a(this);
        }
        return super.toString();
    }
}
