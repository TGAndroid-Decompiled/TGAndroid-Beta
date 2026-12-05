package defpackage;
public final class rya implements Runnable {
    public final byte a;
    public final d2b b;
    public final long c;

    public rya(d2b d2bVar, long j, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.T1(j);
                return;
            case 1:
                d2bVar.T1(j);
                return;
            case 2:
                pya pyaVar = d2bVar.o3;
                d2bVar.u2(1, true, null);
                if (j > 0) {
                    pl.r(pyaVar);
                    pl.e3(pyaVar);
                    return;
                }
                return;
            case 3:
                d2bVar.T1(j);
                return;
            case 4:
                d2bVar.T1(j);
                return;
            case 5:
                h6b h6bVar = new h6b(d2bVar.getContext(), d2bVar.H0, this.c, 10, null, new pza(d2bVar, new boolean[]{false}, (byte) 4), 0L);
                h6bVar.setOnDismissListener(new yza(d2bVar, (byte) 0));
                h6bVar.show();
                return;
            case 6:
                d2bVar.P1(j);
                return;
            case 7:
                d2bVar.T1(j);
                return;
            case 8:
                d2bVar.P1(j);
                return;
            case 9:
                d2bVar.T1(j);
                return;
            case 10:
                d2bVar.P1(j);
                return;
            case 11:
                d2bVar.T1(j);
                return;
            default:
                d2bVar.P1(j);
                return;
        }
    }
}
