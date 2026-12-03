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
                ec3 ec3Var = ((p84) ((xlc) qibVar.c)).a.s;
                ck R = ec3Var.R((t37) ec3Var.d.e);
                ec3Var.V(R, 1018, new ac3(R, i, j));
                return;
            default:
                String str2 = hic.a;
                ec3 ec3Var2 = ((p84) ((xlc) qibVar.c)).a.s;
                ck R2 = ec3Var2.R((t37) ec3Var2.d.e);
                ec3Var2.V(R2, 1021, new ac3(R2, j, i));
                return;
        }
    }

    public vlc(qib qibVar, long j, int i) {
        this.b = qibVar;
        this.c = j;
        this.d = i;
    }
}
