package defpackage;
public final class vlc implements Runnable {
    public final byte a;
    public final pib b;
    public final ob3 c;

    public vlc(pib pibVar, ob3 ob3Var, byte b) {
        this.a = b;
        this.b = pibVar;
        this.c = ob3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pib pibVar = this.b;
                ob3 ob3Var = this.c;
                String str = gic.a;
                dc3 dc3Var = ((o84) ((wlc) pibVar.c)).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1015, new zb3(U, ob3Var, (byte) 24));
                return;
            default:
                pib pibVar2 = this.b;
                ob3 ob3Var2 = this.c;
                synchronized (ob3Var2) {
                }
                String str2 = gic.a;
                t84 t84Var = ((o84) ((wlc) pibVar2.c)).a;
                dc3 dc3Var2 = t84Var.s;
                bk R = dc3Var2.R((r37) dc3Var2.d.e);
                dc3Var2.V(R, 1020, new dv2(R, ob3Var2, (byte) 17));
                t84Var.S = null;
                return;
        }
    }
}
