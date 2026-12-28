package defpackage;
public final class nza implements Runnable {
    public final byte a;
    public final c3b b;
    public final long c;

    public nza(c3b c3bVar, long j, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                c3bVar.Y1(j);
                return;
            case 1:
                c3bVar.Y1(j);
                return;
            case 2:
                lza lzaVar = c3bVar.y3;
                c3bVar.D2(1, true, null);
                if (j > 0) {
                    nm.r(lzaVar);
                    nm.h3(lzaVar);
                    return;
                }
                return;
            case 3:
                c3bVar.Y1(j);
                return;
            case 4:
                h7b h7bVar = new h7b(c3bVar.getContext(), c3bVar.K0, this.c, 10, null, new r0b(c3bVar, new boolean[]{false}, (byte) 4), 0L);
                h7bVar.setOnDismissListener(new t0b(c3bVar, (byte) 0));
                h7bVar.show();
                return;
            case 5:
                c3bVar.Y1(j);
                return;
            case 6:
                c3bVar.U1(j);
                return;
            case 7:
                c3bVar.Y1(j);
                return;
            case 8:
                c3bVar.U1(j);
                return;
            case 9:
                c3bVar.Y1(j);
                return;
            case 10:
                c3bVar.U1(j);
                return;
            case 11:
                c3bVar.Y1(j);
                return;
            default:
                c3bVar.U1(j);
                return;
        }
    }
}
