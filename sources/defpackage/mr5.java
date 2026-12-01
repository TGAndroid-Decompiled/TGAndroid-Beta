package defpackage;
public final class mr5 extends v2 {
    public final or5 d;

    public mr5(or5 or5Var, int i) {
        super(or5Var.size(), i);
        this.d = or5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
