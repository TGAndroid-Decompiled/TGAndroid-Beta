package defpackage;
public final class qr5 extends sq5 {
    public final br5 c;

    public qr5(br5 br5Var) {
        this.c = br5Var;
    }

    @Override
    public final Object get(int i) {
        br5 br5Var = this.c;
        switch (br5Var.d) {
            case 0:
                zt7 zt7Var = ((ed9) br5Var.e).e;
                u0f.j(i, zt7Var.c);
                return new yt7(zt7Var, i);
            default:
                zt7 zt7Var2 = ((ed9) br5Var.e).e;
                u0f.j(i, zt7Var2.c);
                return zt7Var2.a[i];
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
