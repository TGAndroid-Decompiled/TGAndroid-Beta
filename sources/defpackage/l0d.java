package defpackage;
public final class l0d implements Runnable {
    public final byte a = 0;
    public final iga b;
    public final long c;
    public final int d;

    public l0d(iga igaVar, int i, long j) {
        this.b = igaVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        iga igaVar = this.b;
        switch (b) {
            case 0:
                String str = ovc.a;
                je3 je3Var = ((pc4) ((n0d) igaVar.c)).a.s;
                pk R = je3Var.R((sb7) je3Var.d.e);
                je3Var.V(R, 1018, new fe3(R, i, j));
                return;
            default:
                String str2 = ovc.a;
                je3 je3Var2 = ((pc4) ((n0d) igaVar.c)).a.s;
                pk R2 = je3Var2.R((sb7) je3Var2.d.e);
                je3Var2.V(R2, 1021, new fe3(R2, j, i));
                return;
        }
    }

    public l0d(iga igaVar, long j, int i) {
        this.b = igaVar;
        this.c = j;
        this.d = i;
    }
}
