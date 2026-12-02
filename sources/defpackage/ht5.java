package defpackage;
public final class ht5 extends js5 {
    public final ss5 c;

    public ht5(ss5 ss5Var) {
        this.c = ss5Var;
    }

    @Override
    public final Object get(int i) {
        ss5 ss5Var = this.c;
        switch (ss5Var.d) {
            case 0:
                uv7 uv7Var = ((ze9) ss5Var.e).e;
                w2f.j(i, uv7Var.c);
                return new tv7(uv7Var, i);
            default:
                uv7 uv7Var2 = ((ze9) ss5Var.e).e;
                w2f.j(i, uv7Var2.c);
                return uv7Var2.a[i];
        }
    }

    @Override
    public final boolean m() {
        return this.c.m();
    }

    @Override
    public final int size() {
        return this.c.size();
    }
}
