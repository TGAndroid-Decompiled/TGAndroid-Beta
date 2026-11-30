package defpackage;
public final class om1 implements Runnable {
    public final byte a;
    public final cv1 b;
    public final ww9 c;
    public final String d;

    public om1(cv1 cv1Var, ww9 ww9Var, String str, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = ww9Var;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ww9 ww9Var = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                ww9Var.dismiss();
                gl.g(str);
                e31.b0(cv1Var).i(sc6.M0(2131746054, null)).j();
                return;
            case 1:
                cv1Var.getClass();
                ww9Var.dismiss();
                gl.g(str);
                e31.b0(cv1Var).i(sc6.M0(2131742844, null)).j();
                return;
            case 2:
                ww9Var.dismiss();
                gl.g(str);
                e31.b0(cv1Var).i(sc6.M0(2131752526, null)).j();
                return;
            default:
                ww9Var.dismiss();
                gl.g("@".concat(str));
                e31.b0(cv1Var).i(sc6.M0(2131743312, null)).j();
                return;
        }
    }
}
