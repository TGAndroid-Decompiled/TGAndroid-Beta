package defpackage;
public final class dxa implements Runnable {
    public final byte a;
    public final q0b b;
    public final long c;

    public dxa(q0b q0bVar, long j, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                q0bVar.T1(j);
                return;
            case 1:
                q0bVar.T1(j);
                return;
            case 2:
                bxa bxaVar = q0bVar.o3;
                q0bVar.u2(1, true, null);
                if (j > 0) {
                    pl.r(bxaVar);
                    pl.e3(bxaVar);
                    return;
                }
                return;
            case 3:
                q0bVar.T1(j);
                return;
            case 4:
                q0bVar.T1(j);
                return;
            case 5:
                v4b v4bVar = new v4b(q0bVar.getContext(), q0bVar.H0, this.c, 10, null, new kca(q0bVar, new boolean[]{false}, (byte) 23), 0L);
                v4bVar.setOnDismissListener(new lya(q0bVar, (byte) 0));
                v4bVar.show();
                return;
            case 6:
                q0bVar.P1(j);
                return;
            case 7:
                q0bVar.T1(j);
                return;
            case 8:
                q0bVar.P1(j);
                return;
            case 9:
                q0bVar.T1(j);
                return;
            case 10:
                q0bVar.P1(j);
                return;
            case 11:
                q0bVar.T1(j);
                return;
            default:
                q0bVar.P1(j);
                return;
        }
    }
}
