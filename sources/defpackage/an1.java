package defpackage;
public final class an1 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final gz9 c;
    public final String d;

    public an1(ov1 ov1Var, gz9 gz9Var, String str, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = gz9Var;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        gz9 gz9Var = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                gz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ue6.M0(2131746049, null)).j();
                return;
            case 1:
                ov1Var.getClass();
                gz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ue6.M0(2131742839, null)).j();
                return;
            case 2:
                gz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ue6.M0(2131752526, null)).j();
                return;
            default:
                gz9Var.dismiss();
                gl.g("@".concat(str));
                p31.b0(ov1Var).i(ue6.M0(2131743307, null)).j();
                return;
        }
    }
}
