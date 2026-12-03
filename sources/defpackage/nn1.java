package defpackage;
public final class nn1 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final vz9 c;
    public final String d;

    public nn1(bw1 bw1Var, vz9 vz9Var, String str, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = vz9Var;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        vz9 vz9Var = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                vz9Var.dismiss();
                ol.g(str);
                b41.b0(bw1Var).i(of6.M0(2131746049, null)).j();
                return;
            case 1:
                bw1Var.getClass();
                vz9Var.dismiss();
                ol.g(str);
                b41.b0(bw1Var).i(of6.M0(2131742838, null)).j();
                return;
            case 2:
                vz9Var.dismiss();
                ol.g(str);
                b41.b0(bw1Var).i(of6.M0(2131752526, null)).j();
                return;
            default:
                vz9Var.dismiss();
                ol.g("@".concat(str));
                b41.b0(bw1Var).i(of6.M0(2131743306, null)).j();
                return;
        }
    }
}
