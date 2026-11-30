package defpackage;
public final class sjc implements Runnable {
    public final byte a = 0;
    public final gbb b;
    public final long c;
    public final int d;

    public sjc(gbb gbbVar, int i, long j) {
        this.b = gbbVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        gbb gbbVar = this.b;
        switch (b) {
            case 0:
                String str = egc.a;
                qa3 qa3Var = ((y64) ((ujc) gbbVar.c)).a.s;
                uj R = qa3Var.R((a27) qa3Var.d.e);
                qa3Var.V(R, 1018, new ma3(R, i, j));
                return;
            default:
                String str2 = egc.a;
                qa3 qa3Var2 = ((y64) ((ujc) gbbVar.c)).a.s;
                uj R2 = qa3Var2.R((a27) qa3Var2.d.e);
                qa3Var2.V(R2, 1021, new ma3(R2, j, i));
                return;
        }
    }

    public sjc(gbb gbbVar, long j, int i) {
        this.b = gbbVar;
        this.c = j;
        this.d = i;
    }
}
