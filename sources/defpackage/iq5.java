package defpackage;
public final class iq5 extends v2 {
    public final kq5 d;

    public iq5(kq5 kq5Var, int i) {
        super(kq5Var.size(), i);
        this.d = kq5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
