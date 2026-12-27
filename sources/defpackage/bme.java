package defpackage;
public final class bme implements Runnable {
    public final byte a = 0;
    public final l8b b;
    public final long c;
    public final int d;

    public bme(l8b l8bVar, int i, long j) {
        this.b = l8bVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        l8b l8bVar = this.b;
        switch (b) {
            case 0:
                String str = ghe.a;
                ff3 ff3Var = ((nd4) ((dme) l8bVar.c)).a.s;
                nl R = ff3Var.R((xc7) ff3Var.d.e);
                ff3Var.V(R, 1018, new bf3(R, i, j));
                return;
            default:
                String str2 = ghe.a;
                ff3 ff3Var2 = ((nd4) ((dme) l8bVar.c)).a.s;
                nl R2 = ff3Var2.R((xc7) ff3Var2.d.e);
                ff3Var2.V(R2, 1021, new bf3(R2, j, i));
                return;
        }
    }

    public bme(l8b l8bVar, long j, int i) {
        this.b = l8bVar;
        this.c = j;
        this.d = i;
    }
}
