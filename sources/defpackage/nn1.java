package defpackage;
public final class nn1 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final d1a c;
    public final String d;

    public nn1(bw1 bw1Var, d1a d1aVar, String str, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = d1aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        d1a d1aVar = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                d1aVar.dismiss();
                pl.g(str);
                c41.b0(bw1Var).i(ag6.M0(2131746009, null)).j();
                return;
            case 1:
                bw1Var.getClass();
                d1aVar.dismiss();
                pl.g(str);
                c41.b0(bw1Var).i(ag6.M0(2131742793, null)).j();
                return;
            case 2:
                d1aVar.dismiss();
                pl.g("@".concat(str));
                c41.b0(bw1Var).i(ag6.M0(2131743261, null)).j();
                return;
            default:
                d1aVar.dismiss();
                pl.g(str);
                c41.b0(bw1Var).i(ag6.M0(2131752526, null)).j();
                return;
        }
    }
}
