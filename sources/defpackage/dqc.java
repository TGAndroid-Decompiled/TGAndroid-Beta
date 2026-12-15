package defpackage;
public final class dqc implements Runnable {
    public final byte a = 0;
    public final qgc b;
    public final long c;
    public final int d;

    public dqc(qgc qgcVar, int i, long j) {
        this.b = qgcVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        qgc qgcVar = this.b;
        switch (b) {
            case 0:
                String str = nmc.a;
                zc3 zc3Var = ((l94) ((fqc) qgcVar.c)).a.s;
                ok R = zc3Var.R((z57) zc3Var.d.e);
                zc3Var.V(R, 1018, new vc3(R, i, j));
                return;
            default:
                String str2 = nmc.a;
                zc3 zc3Var2 = ((l94) ((fqc) qgcVar.c)).a.s;
                ok R2 = zc3Var2.R((z57) zc3Var2.d.e);
                zc3Var2.V(R2, 1021, new vc3(R2, j, i));
                return;
        }
    }

    public dqc(qgc qgcVar, long j, int i) {
        this.b = qgcVar;
        this.c = j;
        this.d = i;
    }
}
