package defpackage;
public final class is5 extends v2 {
    public final ks5 d;

    public is5(ks5 ks5Var, int i) {
        super(ks5Var.size(), i);
        this.d = ks5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
