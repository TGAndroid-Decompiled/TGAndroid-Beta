package defpackage;
public final class kic implements Runnable {
    public final byte a = 0;
    public final z9b b;
    public final long c;
    public final int d;

    public kic(z9b z9bVar, int i, long j) {
        this.b = z9bVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        z9b z9bVar = this.b;
        switch (b) {
            case 0:
                String str = xec.a;
                na3 na3Var = ((w64) ((mic) z9bVar.c)).a.s;
                tj R = na3Var.R((z07) na3Var.d.e);
                na3Var.V(R, 1018, new ja3(R, i, j));
                return;
            default:
                String str2 = xec.a;
                na3 na3Var2 = ((w64) ((mic) z9bVar.c)).a.s;
                tj R2 = na3Var2.R((z07) na3Var2.d.e);
                na3Var2.V(R2, 1021, new ja3(R2, j, i));
                return;
        }
    }

    public kic(z9b z9bVar, long j, int i) {
        this.b = z9bVar;
        this.c = j;
        this.d = i;
    }
}
