package defpackage;
public final class j1d implements Runnable {
    public final byte a = 0;
    public final t7b b;
    public final long c;
    public final int d;

    public j1d(t7b t7bVar, int i, long j) {
        this.b = t7bVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        t7b t7bVar = this.b;
        switch (b) {
            case 0:
                String str = swc.a;
                lf3 lf3Var = ((sd4) ((m1d) t7bVar.c)).a.s;
                pl R = lf3Var.R((qc7) lf3Var.d.e);
                lf3Var.V(R, 1018, new hf3(R, i, j));
                return;
            default:
                String str2 = swc.a;
                lf3 lf3Var2 = ((sd4) ((m1d) t7bVar.c)).a.s;
                pl R2 = lf3Var2.R((qc7) lf3Var2.d.e);
                lf3Var2.V(R2, 1021, new hf3(R2, j, i));
                return;
        }
    }

    public j1d(t7b t7bVar, long j, int i) {
        this.b = t7bVar;
        this.c = j;
        this.d = i;
    }
}
