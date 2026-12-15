package defpackage;
public final class fqc implements Runnable {
    public final byte a = 0;
    public final sgc b;
    public final long c;
    public final int d;

    public fqc(sgc sgcVar, int i, long j) {
        this.b = sgcVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        sgc sgcVar = this.b;
        switch (b) {
            case 0:
                String str = pmc.a;
                zc3 zc3Var = ((m94) ((hqc) sgcVar.c)).a.s;
                ok R = zc3Var.R((a67) zc3Var.d.e);
                zc3Var.V(R, 1018, new vc3(R, i, j));
                return;
            default:
                String str2 = pmc.a;
                zc3 zc3Var2 = ((m94) ((hqc) sgcVar.c)).a.s;
                ok R2 = zc3Var2.R((a67) zc3Var2.d.e);
                zc3Var2.V(R2, 1021, new vc3(R2, j, i));
                return;
        }
    }

    public fqc(sgc sgcVar, long j, int i) {
        this.b = sgcVar;
        this.c = j;
        this.d = i;
    }
}
