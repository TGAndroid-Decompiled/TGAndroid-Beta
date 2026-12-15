package defpackage;
public final class un1 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final j3a c;
    public final String d;

    public un1(gw1 gw1Var, j3a j3aVar, String str, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = j3aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        j3a j3aVar = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                j3aVar.dismiss();
                bm.g(str);
                m41.b0(gw1Var).i(hi6.M0(2131745977, null)).j();
                return;
            case 1:
                gw1Var.getClass();
                j3aVar.dismiss();
                bm.g(str);
                m41.b0(gw1Var).i(hi6.M0(2131742754, null)).j();
                return;
            case 2:
                j3aVar.dismiss();
                bm.g("@".concat(str));
                m41.b0(gw1Var).i(hi6.M0(2131743223, null)).j();
                return;
            default:
                j3aVar.dismiss();
                bm.g(str);
                m41.b0(gw1Var).i(hi6.M0(2131752528, null)).j();
                return;
        }
    }
}
