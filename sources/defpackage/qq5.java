package defpackage;
public final class qq5 extends v2 {
    public final sq5 d;

    public qq5(sq5 sq5Var, int i) {
        super(sq5Var.size(), i);
        this.d = sq5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
