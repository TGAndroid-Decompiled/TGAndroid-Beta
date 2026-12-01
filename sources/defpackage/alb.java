package defpackage;
public abstract class alb extends ey2 implements ru4 {
    private final int arity;

    public alb(int i, dy2 dy2Var) {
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
            ld9.a.getClass();
            return md9.a(this);
        }
        return super.toString();
    }
}
