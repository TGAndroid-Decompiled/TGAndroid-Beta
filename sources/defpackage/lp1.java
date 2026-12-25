package defpackage;
public final class lp1 implements Runnable {
    public final byte a;
    public final wx1 b;
    public final qba c;
    public final String d;

    public lp1(wx1 wx1Var, qba qbaVar, String str, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = qbaVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        qba qbaVar = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                qbaVar.dismiss();
                cn.g(str);
                b61.b0(wx1Var).i(uo6.M0(2131745899, null)).j();
                return;
            case 1:
                wx1Var.getClass();
                qbaVar.dismiss();
                cn.g(str);
                b61.b0(wx1Var).i(uo6.M0(2131742645, null)).j();
                return;
            case 2:
                qbaVar.dismiss();
                cn.g(str);
                b61.b0(wx1Var).i(uo6.M0(2131752496, null)).j();
                return;
            default:
                qbaVar.dismiss();
                cn.g("@".concat(str));
                b61.b0(wx1Var).i(uo6.M0(2131743114, null)).j();
                return;
        }
    }
}
