package defpackage;
public final class mn1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final ex9 c;
    public final String d;

    public mn1(zv1 zv1Var, ex9 ex9Var, String str, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = ex9Var;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ex9 ex9Var = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                ex9Var.dismiss();
                hm.g(str);
                d41.b0(zv1Var).i(nd6.M0(2131746030, null)).j();
                return;
            case 1:
                zv1Var.getClass();
                ex9Var.dismiss();
                hm.g(str);
                d41.b0(zv1Var).i(nd6.M0(2131742820, null)).j();
                return;
            case 2:
                ex9Var.dismiss();
                hm.g(str);
                d41.b0(zv1Var).i(nd6.M0(2131752502, null)).j();
                return;
            default:
                ex9Var.dismiss();
                hm.g("@".concat(str));
                d41.b0(zv1Var).i(nd6.M0(2131743288, null)).j();
                return;
        }
    }
}
