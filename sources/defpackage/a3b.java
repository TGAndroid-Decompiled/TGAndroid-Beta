package defpackage;
public final class a3b implements Runnable {
    public final byte a;
    public final o6b b;
    public final long c;

    public a3b(o6b o6bVar, long j, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                o6bVar.Y1(j);
                return;
            case 1:
                o6bVar.Y1(j);
                return;
            case 2:
                y2b y2bVar = o6bVar.v3;
                o6bVar.D2(1, true, null);
                if (j > 0) {
                    bm.r(y2bVar);
                    bm.g3(y2bVar);
                    return;
                }
                return;
            case 3:
                o6bVar.Y1(j);
                return;
            case 4:
                uab uabVar = new uab(o6bVar.getContext(), o6bVar.H0, this.c, 10, null, new qma(o6bVar, new boolean[]{false}, (byte) 25), 0L);
                uabVar.setOnDismissListener(new h4b(o6bVar, (byte) 0));
                uabVar.show();
                return;
            case 5:
                o6bVar.Y1(j);
                return;
            case 6:
                o6bVar.U1(j);
                return;
            case 7:
                o6bVar.Y1(j);
                return;
            case 8:
                o6bVar.U1(j);
                return;
            case 9:
                o6bVar.Y1(j);
                return;
            case 10:
                o6bVar.U1(j);
                return;
            case 11:
                o6bVar.Y1(j);
                return;
            default:
                o6bVar.U1(j);
                return;
        }
    }
}
