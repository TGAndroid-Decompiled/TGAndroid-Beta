package defpackage;
public final class pza implements Runnable {
    public final byte a;
    public final d3b b;
    public final long c;

    public pza(d3b d3bVar, long j, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.V1(j);
                return;
            case 1:
                d3bVar.V1(j);
                return;
            case 2:
                nza nzaVar = d3bVar.s3;
                d3bVar.x2(1, true, null);
                if (j > 0) {
                    am.r(nzaVar);
                    am.f3(nzaVar);
                    return;
                }
                return;
            case 3:
                d3bVar.V1(j);
                return;
            case 4:
                d3bVar.V1(j);
                return;
            case 5:
                d3bVar.R1(j);
                return;
            case 6:
                i7b i7bVar = new i7b(d3bVar.getContext(), d3bVar.H0, this.c, 10, null, new zpa(d3bVar, new boolean[]{false}, (byte) 14), 0L);
                i7bVar.setOnDismissListener(new l0b(d3bVar, (byte) 1));
                i7bVar.show();
                return;
            case 7:
                d3bVar.V1(j);
                return;
            case 8:
                d3bVar.R1(j);
                return;
            case 9:
                d3bVar.V1(j);
                return;
            case 10:
                d3bVar.R1(j);
                return;
            case 11:
                d3bVar.V1(j);
                return;
            default:
                d3bVar.R1(j);
                return;
        }
    }
}
