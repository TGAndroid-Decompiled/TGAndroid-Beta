package defpackage;
public final class a18 implements Runnable {
    public final byte a;
    public final d18 b;
    public final qba c;
    public final String d;

    public a18(d18 d18Var, qba qbaVar, String str, byte b) {
        this.a = b;
        this.b = d18Var;
        this.c = qbaVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        qba qbaVar = this.c;
        d18 d18Var = this.b;
        switch (b) {
            case 0:
                qbaVar.dismiss();
                cn.g(str);
                b61.b0(d18Var.a).i(uo6.M0(2131742645, null)).j();
                return;
            case 1:
                d18Var.getClass();
                qbaVar.dismiss();
                cn.g("@".concat(str));
                b61.b0(d18Var.a).i(uo6.M0(2131743114, null)).j();
                return;
            case 2:
                qbaVar.dismiss();
                cn.g(str);
                b61.b0(d18Var.a).i(uo6.M0(2131752496, null)).j();
                return;
            default:
                qbaVar.dismiss();
                cn.g(str);
                b61.b0(d18Var.a).i(uo6.M0(2131745899, null)).j();
                return;
        }
    }
}
