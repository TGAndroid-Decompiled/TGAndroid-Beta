package defpackage;
public final class gs5 extends v2 {
    public final is5 d;

    public gs5(is5 is5Var, int i) {
        super(is5Var.size(), i);
        this.d = is5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
