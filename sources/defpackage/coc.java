package defpackage;
public final class coc implements Runnable {
    public final byte a = 0;
    public final qec b;
    public final long c;
    public final int d;

    public coc(qec qecVar, int i, long j) {
        this.b = qecVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        qec qecVar = this.b;
        switch (b) {
            case 0:
                String str = nkc.a;
                lc3 lc3Var = ((v84) ((eoc) qecVar.c)).a.s;
                nk R = lc3Var.R((b57) lc3Var.d.e);
                lc3Var.V(R, 1018, new hc3(R, i, j));
                return;
            default:
                String str2 = nkc.a;
                lc3 lc3Var2 = ((v84) ((eoc) qecVar.c)).a.s;
                nk R2 = lc3Var2.R((b57) lc3Var2.d.e);
                lc3Var2.V(R2, 1021, new hc3(R2, j, i));
                return;
        }
    }

    public coc(qec qecVar, long j, int i) {
        this.b = qecVar;
        this.c = j;
        this.d = i;
    }
}
