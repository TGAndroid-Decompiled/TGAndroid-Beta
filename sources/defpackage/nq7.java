package defpackage;
public final class nq7 implements Runnable {
    public final byte a;
    public final qq7 b;
    public final gz9 c;
    public final String d;

    public nq7(qq7 qq7Var, gz9 gz9Var, String str, byte b) {
        this.a = b;
        this.b = qq7Var;
        this.c = gz9Var;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        gz9 gz9Var = this.c;
        qq7 qq7Var = this.b;
        switch (b) {
            case 0:
                gz9Var.dismiss();
                gl.g(str);
                p31.b0(qq7Var.a).i(ue6.M0(2131742839, null)).j();
                return;
            case 1:
                qq7Var.getClass();
                gz9Var.dismiss();
                gl.g("@".concat(str));
                p31.b0(qq7Var.a).i(ue6.M0(2131743307, null)).j();
                return;
            case 2:
                gz9Var.dismiss();
                gl.g(str);
                p31.b0(qq7Var.a).i(ue6.M0(2131752526, null)).j();
                return;
            default:
                gz9Var.dismiss();
                gl.g(str);
                p31.b0(qq7Var.a).i(ue6.M0(2131746049, null)).j();
                return;
        }
    }
}
