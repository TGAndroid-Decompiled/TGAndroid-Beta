package defpackage;
public final class uu5 extends v2 {
    public final wu5 d;

    public uu5(wu5 wu5Var, int i) {
        super(wu5Var.size(), i);
        this.d = wu5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
