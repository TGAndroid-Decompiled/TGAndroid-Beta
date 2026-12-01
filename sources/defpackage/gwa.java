package defpackage;
public final class gwa implements Runnable {
    public final byte a;
    public final tza b;
    public final long c;

    public gwa(tza tzaVar, long j, byte b) {
        this.a = b;
        this.b = tzaVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                tzaVar.T1(j);
                return;
            case 1:
                tzaVar.T1(j);
                return;
            case 2:
                ewa ewaVar = tzaVar.o3;
                tzaVar.u2(1, true, null);
                if (j > 0) {
                    gl.r(ewaVar);
                    gl.d3(ewaVar);
                    return;
                }
                return;
            case 3:
                tzaVar.T1(j);
                return;
            case 4:
                tzaVar.T1(j);
                return;
            case 5:
                y3b y3bVar = new y3b(tzaVar.getContext(), tzaVar.H0, this.c, 10, null, new yba(tzaVar, new boolean[]{false}, (byte) 22), 0L);
                y3bVar.setOnDismissListener(new oxa(tzaVar, (byte) 0));
                y3bVar.show();
                return;
            case 6:
                tzaVar.P1(j);
                return;
            case 7:
                tzaVar.T1(j);
                return;
            case 8:
                tzaVar.P1(j);
                return;
            case 9:
                tzaVar.T1(j);
                return;
            case 10:
                tzaVar.P1(j);
                return;
            case 11:
                tzaVar.T1(j);
                return;
            default:
                tzaVar.P1(j);
                return;
        }
    }
}
