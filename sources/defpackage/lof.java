package defpackage;
public final class lof implements Runnable {
    public final byte a = 0;
    public final xc9 b;
    public final long c;
    public final int d;

    public lof(xc9 xc9Var, int i, long j) {
        this.b = xc9Var;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        xc9 xc9Var = this.b;
        switch (b) {
            case 0:
                String str = pjf.a;
                ua3 ua3Var = ((y74) ((nof) xc9Var.c)).a.s;
                cl R = ua3Var.R((k37) ua3Var.d.e);
                ua3Var.V(R, 1018, new qa3(R, i, j));
                return;
            default:
                String str2 = pjf.a;
                ua3 ua3Var2 = ((y74) ((nof) xc9Var.c)).a.s;
                cl R2 = ua3Var2.R((k37) ua3Var2.d.e);
                ua3Var2.V(R2, 1021, new qa3(R2, j, i));
                return;
        }
    }

    public lof(xc9 xc9Var, long j, int i) {
        this.b = xc9Var;
        this.c = j;
        this.d = i;
    }
}
