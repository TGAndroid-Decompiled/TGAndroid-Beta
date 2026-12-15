package defpackage;
public final class un1 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final m3a c;
    public final String d;

    public un1(gw1 gw1Var, m3a m3aVar, String str, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = m3aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        m3a m3aVar = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                m3aVar.dismiss();
                bm.g(str);
                m41.b0(gw1Var).i(ki6.M0(2131745977, null)).j();
                return;
            case 1:
                gw1Var.getClass();
                m3aVar.dismiss();
                bm.g(str);
                m41.b0(gw1Var).i(ki6.M0(2131742754, null)).j();
                return;
            case 2:
                m3aVar.dismiss();
                bm.g("@".concat(str));
                m41.b0(gw1Var).i(ki6.M0(2131743223, null)).j();
                return;
            default:
                m3aVar.dismiss();
                bm.g(str);
                m41.b0(gw1Var).i(ki6.M0(2131752528, null)).j();
                return;
        }
    }
}
