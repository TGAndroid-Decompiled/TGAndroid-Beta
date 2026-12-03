package defpackage;
public final class dr7 implements Runnable {
    public final byte a;
    public final gr7 b;
    public final wz9 c;
    public final String d;

    public dr7(gr7 gr7Var, wz9 wz9Var, String str, byte b) {
        this.a = b;
        this.b = gr7Var;
        this.c = wz9Var;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        wz9 wz9Var = this.c;
        gr7 gr7Var = this.b;
        switch (b) {
            case 0:
                wz9Var.dismiss();
                pl.g(str);
                c41.b0(gr7Var.a).i(qf6.M0(2131742836, null)).j();
                return;
            case 1:
                gr7Var.getClass();
                wz9Var.dismiss();
                pl.g("@".concat(str));
                c41.b0(gr7Var.a).i(qf6.M0(2131743304, null)).j();
                return;
            case 2:
                wz9Var.dismiss();
                pl.g(str);
                c41.b0(gr7Var.a).i(qf6.M0(2131752526, null)).j();
                return;
            default:
                wz9Var.dismiss();
                pl.g(str);
                c41.b0(gr7Var.a).i(qf6.M0(2131746049, null)).j();
                return;
        }
    }
}
