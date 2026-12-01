package defpackage;
public final class nr5 extends v2 {
    public final pr5 d;

    public nr5(pr5 pr5Var, int i) {
        super(pr5Var.size(), i);
        this.d = pr5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
