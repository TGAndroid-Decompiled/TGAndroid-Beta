package defpackage;
public final class knc implements Runnable {
    public final byte a = 0;
    public final dkb b;
    public final long c;
    public final int d;

    public knc(dkb dkbVar, int i, long j) {
        this.b = dkbVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        dkb dkbVar = this.b;
        switch (b) {
            case 0:
                String str = wjc.a;
                dc3 dc3Var = ((o84) ((mnc) dkbVar.c)).a.s;
                ck R = dc3Var.R((d47) dc3Var.d.e);
                dc3Var.V(R, 1018, new zb3(R, i, j));
                return;
            default:
                String str2 = wjc.a;
                dc3 dc3Var2 = ((o84) ((mnc) dkbVar.c)).a.s;
                ck R2 = dc3Var2.R((d47) dc3Var2.d.e);
                dc3Var2.V(R2, 1021, new zb3(R2, j, i));
                return;
        }
    }

    public knc(dkb dkbVar, long j, int i) {
        this.b = dkbVar;
        this.c = j;
        this.d = i;
    }
}
