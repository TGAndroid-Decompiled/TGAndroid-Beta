package defpackage;
public final class o18 implements Runnable {
    public final byte a;
    public final r18 b;
    public final qca c;
    public final String d;

    public o18(r18 r18Var, qca qcaVar, String str, byte b) {
        this.a = b;
        this.b = r18Var;
        this.c = qcaVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        qca qcaVar = this.c;
        r18 r18Var = this.b;
        switch (b) {
            case 0:
                qcaVar.dismiss();
                cn.g(str);
                d61.b0(r18Var.a).i(xo6.M0(2131742642, null)).j();
                return;
            case 1:
                r18Var.getClass();
                qcaVar.dismiss();
                cn.g("@".concat(str));
                d61.b0(r18Var.a).i(xo6.M0(2131743111, null)).j();
                return;
            case 2:
                qcaVar.dismiss();
                cn.g(str);
                d61.b0(r18Var.a).i(xo6.M0(2131752496, null)).j();
                return;
            default:
                qcaVar.dismiss();
                cn.g(str);
                d61.b0(r18Var.a).i(xo6.M0(2131745896, null)).j();
                return;
        }
    }
}
