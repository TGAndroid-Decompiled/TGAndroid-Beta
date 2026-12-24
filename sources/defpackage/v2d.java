package defpackage;
public final class v2d implements Runnable {
    public final byte a = 0;
    public final s8b b;
    public final long c;
    public final int d;

    public v2d(s8b s8bVar, int i, long j) {
        this.b = s8bVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        s8b s8bVar = this.b;
        switch (b) {
            case 0:
                String str = ayc.a;
                nf3 nf3Var = ((ud4) ((x2d) s8bVar.c)).a.s;
                pl R = nf3Var.R((fd7) nf3Var.d.e);
                nf3Var.V(R, 1018, new jf3(R, i, j));
                return;
            default:
                String str2 = ayc.a;
                nf3 nf3Var2 = ((ud4) ((x2d) s8bVar.c)).a.s;
                pl R2 = nf3Var2.R((fd7) nf3Var2.d.e);
                nf3Var2.V(R2, 1021, new jf3(R2, j, i));
                return;
        }
    }

    public v2d(s8b s8bVar, long j, int i) {
        this.b = s8bVar;
        this.c = j;
        this.d = i;
    }
}
