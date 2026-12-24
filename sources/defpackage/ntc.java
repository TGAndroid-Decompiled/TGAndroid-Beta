package defpackage;
public final class ntc implements Runnable {
    public final byte a = 0;
    public final zob b;
    public final long c;
    public final int d;

    public ntc(zob zobVar, int i, long j) {
        this.b = zobVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        zob zobVar = this.b;
        switch (b) {
            case 0:
                String str = spc.a;
                uc3 uc3Var = ((j94) ((qtc) zobVar.c)).a.s;
                ok R = uc3Var.R((f77) uc3Var.d.e);
                uc3Var.V(R, 1018, new qc3(R, i, j));
                return;
            default:
                String str2 = spc.a;
                uc3 uc3Var2 = ((j94) ((qtc) zobVar.c)).a.s;
                ok R2 = uc3Var2.R((f77) uc3Var2.d.e);
                uc3Var2.V(R2, 1021, new qc3(R2, j, i));
                return;
        }
    }

    public ntc(zob zobVar, long j, int i) {
        this.b = zobVar;
        this.c = j;
        this.d = i;
    }
}
