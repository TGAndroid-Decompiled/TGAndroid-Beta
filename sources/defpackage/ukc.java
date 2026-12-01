package defpackage;
public final class ukc implements Runnable {
    public final byte a = 0;
    public final thb b;
    public final long c;
    public final int d;

    public ukc(thb thbVar, int i, long j) {
        this.b = thbVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        thb thbVar = this.b;
        switch (b) {
            case 0:
                String str = ghc.a;
                kb3 kb3Var = ((t74) ((wkc) thbVar.c)).a.s;
                tj R = kb3Var.R((y27) kb3Var.d.e);
                kb3Var.V(R, 1018, new gb3(R, i, j));
                return;
            default:
                String str2 = ghc.a;
                kb3 kb3Var2 = ((t74) ((wkc) thbVar.c)).a.s;
                tj R2 = kb3Var2.R((y27) kb3Var2.d.e);
                kb3Var2.V(R2, 1021, new gb3(R2, j, i));
                return;
        }
    }

    public ukc(thb thbVar, long j, int i) {
        this.b = thbVar;
        this.c = j;
        this.d = i;
    }
}
