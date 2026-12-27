package defpackage;
public final class oab implements Runnable {
    public final byte a;
    public final geb b;
    public final long c;

    public oab(geb gebVar, long j, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                gebVar.Y1(j);
                return;
            case 1:
                gebVar.Y1(j);
                return;
            case 2:
                mab mabVar = gebVar.y3;
                gebVar.D2(1, true, null);
                if (j > 0) {
                    an.r(mabVar);
                    an.h3(mabVar);
                    return;
                }
                return;
            case 3:
                gebVar.Y1(j);
                return;
            case 4:
                lib libVar = new lib(gebVar.getContext(), gebVar.K0, this.c, 10, null, new jbb(gebVar, new boolean[]{false}, (byte) 8), 0L);
                libVar.setOnDismissListener(new vbb(gebVar, (byte) 0));
                libVar.show();
                return;
            case 5:
                gebVar.Y1(j);
                return;
            case 6:
                gebVar.U1(j);
                return;
            case 7:
                gebVar.Y1(j);
                return;
            case 8:
                gebVar.U1(j);
                return;
            case 9:
                gebVar.Y1(j);
                return;
            case 10:
                gebVar.U1(j);
                return;
            case 11:
                gebVar.Y1(j);
                return;
            default:
                gebVar.U1(j);
                return;
        }
    }
}
