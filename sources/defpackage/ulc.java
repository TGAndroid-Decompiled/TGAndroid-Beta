package defpackage;
public final class ulc implements Runnable {
    public final byte a = 0;
    public final pib b;
    public final long c;
    public final int d;

    public ulc(pib pibVar, int i, long j) {
        this.b = pibVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        pib pibVar = this.b;
        switch (b) {
            case 0:
                String str = gic.a;
                dc3 dc3Var = ((o84) ((wlc) pibVar.c)).a.s;
                bk R = dc3Var.R((r37) dc3Var.d.e);
                dc3Var.V(R, 1018, new zb3(R, i, j));
                return;
            default:
                String str2 = gic.a;
                dc3 dc3Var2 = ((o84) ((wlc) pibVar.c)).a.s;
                bk R2 = dc3Var2.R((r37) dc3Var2.d.e);
                dc3Var2.V(R2, 1021, new zb3(R2, j, i));
                return;
        }
    }

    public ulc(pib pibVar, long j, int i) {
        this.b = pibVar;
        this.c = j;
        this.d = i;
    }
}
