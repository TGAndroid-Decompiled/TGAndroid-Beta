package defpackage;
public final class j18 implements Runnable {
    public final byte a;
    public final m18 b;
    public final ica c;
    public final String d;

    public j18(m18 m18Var, ica icaVar, String str, byte b) {
        this.a = b;
        this.b = m18Var;
        this.c = icaVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ica icaVar = this.c;
        m18 m18Var = this.b;
        switch (b) {
            case 0:
                icaVar.dismiss();
                an.g(str);
                x51.b0(m18Var.a).i(qo6.M0(2131742645, null)).j();
                return;
            case 1:
                m18Var.getClass();
                icaVar.dismiss();
                an.g("@".concat(str));
                x51.b0(m18Var.a).i(qo6.M0(2131743114, null)).j();
                return;
            case 2:
                icaVar.dismiss();
                an.g(str);
                x51.b0(m18Var.a).i(qo6.M0(2131752496, null)).j();
                return;
            default:
                icaVar.dismiss();
                an.g(str);
                x51.b0(m18Var.a).i(qo6.M0(2131745899, null)).j();
                return;
        }
    }
}
