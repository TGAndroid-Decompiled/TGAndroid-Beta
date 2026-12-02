package defpackage;
public final class vlc implements Runnable {
    public final byte a = 0;
    public final qib b;
    public final long c;
    public final int d;

    public vlc(qib qibVar, int i, long j) {
        this.b = qibVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        qib qibVar = this.b;
        switch (b) {
            case 0:
                String str = hic.a;
                dc3 dc3Var = ((o84) ((xlc) qibVar.c)).a.s;
                bk R = dc3Var.R((s37) dc3Var.d.e);
                dc3Var.V(R, 1018, new zb3(R, i, j));
                return;
            default:
                String str2 = hic.a;
                dc3 dc3Var2 = ((o84) ((xlc) qibVar.c)).a.s;
                bk R2 = dc3Var2.R((s37) dc3Var2.d.e);
                dc3Var2.V(R2, 1021, new zb3(R2, j, i));
                return;
        }
    }

    public vlc(qib qibVar, long j, int i) {
        this.b = qibVar;
        this.c = j;
        this.d = i;
    }
}
