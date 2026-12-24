package defpackage;
public final class np1 implements Runnable {
    public final byte a;
    public final yx1 b;
    public final qca c;
    public final String d;

    public np1(yx1 yx1Var, qca qcaVar, String str, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = qcaVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        qca qcaVar = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                qcaVar.dismiss();
                cn.g(str);
                d61.b0(yx1Var).i(xo6.M0(2131745896, null)).j();
                return;
            case 1:
                yx1Var.getClass();
                qcaVar.dismiss();
                cn.g(str);
                d61.b0(yx1Var).i(xo6.M0(2131742642, null)).j();
                return;
            case 2:
                qcaVar.dismiss();
                cn.g(str);
                d61.b0(yx1Var).i(xo6.M0(2131752496, null)).j();
                return;
            default:
                qcaVar.dismiss();
                cn.g("@".concat(str));
                d61.b0(yx1Var).i(xo6.M0(2131743111, null)).j();
                return;
        }
    }
}
