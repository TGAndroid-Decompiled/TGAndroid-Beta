package defpackage;
public final class rnc implements Runnable {
    public final byte a = 0;
    public final bec b;
    public final long c;
    public final int d;

    public rnc(bec becVar, int i, long j) {
        this.b = becVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        bec becVar = this.b;
        switch (b) {
            case 0:
                String str = dkc.a;
                ic3 ic3Var = ((s84) ((tnc) becVar.c)).a.s;
                ik R = ic3Var.R((j47) ic3Var.d.e);
                ic3Var.V(R, 1018, new ec3(R, i, j));
                return;
            default:
                String str2 = dkc.a;
                ic3 ic3Var2 = ((s84) ((tnc) becVar.c)).a.s;
                ik R2 = ic3Var2.R((j47) ic3Var2.d.e);
                ic3Var2.V(R2, 1021, new ec3(R2, j, i));
                return;
        }
    }

    public rnc(bec becVar, long j, int i) {
        this.b = becVar;
        this.c = j;
        this.d = i;
    }
}
