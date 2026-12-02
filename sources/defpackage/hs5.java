package defpackage;
public final class hs5 extends v2 {
    public final js5 d;

    public hs5(js5 js5Var, int i) {
        super(js5Var.size(), i);
        this.d = js5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
