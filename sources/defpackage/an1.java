package defpackage;
public final class an1 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final fz9 c;
    public final String d;

    public an1(ov1 ov1Var, fz9 fz9Var, String str, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = fz9Var;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        fz9 fz9Var = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                fz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ve6.M0(2131746054, null)).j();
                return;
            case 1:
                ov1Var.getClass();
                fz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ve6.M0(2131742844, null)).j();
                return;
            case 2:
                fz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ve6.M0(2131752526, null)).j();
                return;
            default:
                fz9Var.dismiss();
                gl.g("@".concat(str));
                p31.b0(ov1Var).i(ve6.M0(2131743312, null)).j();
                return;
        }
    }
}
