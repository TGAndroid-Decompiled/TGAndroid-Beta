package defpackage;
public final class hqc implements Runnable {
    public final byte a = 0;
    public final ugc b;
    public final long c;
    public final int d;

    public hqc(ugc ugcVar, int i, long j) {
        this.b = ugcVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        ugc ugcVar = this.b;
        switch (b) {
            case 0:
                String str = smc.a;
                zc3 zc3Var = ((m94) ((jqc) ugcVar.c)).a.s;
                ok R = zc3Var.R((c67) zc3Var.d.e);
                zc3Var.V(R, 1018, new vc3(R, i, j));
                return;
            default:
                String str2 = smc.a;
                zc3 zc3Var2 = ((m94) ((jqc) ugcVar.c)).a.s;
                ok R2 = zc3Var2.R((c67) zc3Var2.d.e);
                zc3Var2.V(R2, 1021, new vc3(R2, j, i));
                return;
        }
    }

    public hqc(ugc ugcVar, long j, int i) {
        this.b = ugcVar;
        this.c = j;
        this.d = i;
    }
}
