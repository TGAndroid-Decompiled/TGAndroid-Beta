package defpackage;
public final class an1 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final cz9 c;
    public final String d;

    public an1(ov1 ov1Var, cz9 cz9Var, String str, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = cz9Var;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        cz9 cz9Var = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                cz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ue6.M0(2131746054, null)).j();
                return;
            case 1:
                ov1Var.getClass();
                cz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ue6.M0(2131742844, null)).j();
                return;
            case 2:
                cz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ue6.M0(2131752526, null)).j();
                return;
            default:
                cz9Var.dismiss();
                gl.g("@".concat(str));
                p31.b0(ov1Var).i(ue6.M0(2131743312, null)).j();
                return;
        }
    }
}
