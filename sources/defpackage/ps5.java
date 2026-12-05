package defpackage;
public final class ps5 extends v2 {
    public final rs5 d;

    public ps5(rs5 rs5Var, int i) {
        super(rs5Var.size(), i);
        this.d = rs5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
