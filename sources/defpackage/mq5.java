package defpackage;
public final class mq5 extends op5 {
    public final xp5 c;

    public mq5(xp5 xp5Var) {
        this.c = xp5Var;
    }

    @Override
    public final Object get(int i) {
        xp5 xp5Var = this.c;
        switch (xp5Var.d) {
            case 0:
                rs7 rs7Var = ((xb9) xp5Var.e).e;
                yye.j(i, rs7Var.c);
                return new qs7(rs7Var, i);
            default:
                rs7 rs7Var2 = ((xb9) xp5Var.e).e;
                yye.j(i, rs7Var2.c);
                return rs7Var2.a[i];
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
