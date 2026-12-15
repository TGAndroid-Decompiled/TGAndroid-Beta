package defpackage;
public final class vpc implements Runnable {
    public final byte a = 0;
    public final jgc b;
    public final long c;
    public final int d;

    public vpc(jgc jgcVar, int i, long j) {
        this.b = jgcVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        jgc jgcVar = this.b;
        switch (b) {
            case 0:
                String str = gmc.a;
                zc3 zc3Var = ((j94) ((xpc) jgcVar.c)).a.s;
                ok R = zc3Var.R((w57) zc3Var.d.e);
                zc3Var.V(R, 1018, new vc3(R, i, j));
                return;
            default:
                String str2 = gmc.a;
                zc3 zc3Var2 = ((j94) ((xpc) jgcVar.c)).a.s;
                ok R2 = zc3Var2.R((w57) zc3Var2.d.e);
                zc3Var2.V(R2, 1021, new vc3(R2, j, i));
                return;
        }
    }

    public vpc(jgc jgcVar, long j, int i) {
        this.b = jgcVar;
        this.c = j;
        this.d = i;
    }
}
