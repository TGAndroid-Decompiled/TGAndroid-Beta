package defpackage;
public final class mp5 extends v2 {
    public final op5 d;

    public mp5(op5 op5Var, int i) {
        super(op5Var.size(), i);
        this.d = op5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
