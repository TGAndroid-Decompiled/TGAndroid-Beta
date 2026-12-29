package defpackage;
public final class h1b implements Runnable {
    public final byte a;
    public final v4b b;
    public final long c;

    public h1b(v4b v4bVar, long j, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.Y1(j);
                return;
            case 1:
                v4bVar.Y1(j);
                return;
            case 2:
                f1b f1bVar = v4bVar.y3;
                v4bVar.D2(1, true, null);
                if (j > 0) {
                    nm.r(f1bVar);
                    nm.h3(f1bVar);
                    return;
                }
                return;
            case 3:
                v4bVar.Y1(j);
                return;
            case 4:
                a9b a9bVar = new a9b(v4bVar.getContext(), v4bVar.K0, this.c, 10, null, new o1b(v4bVar, new boolean[]{false}, (byte) 9), 0L);
                a9bVar.setOnDismissListener(new n2b(v4bVar, (byte) 0));
                a9bVar.show();
                return;
            case 5:
                v4bVar.Y1(j);
                return;
            case 6:
                v4bVar.U1(j);
                return;
            case 7:
                v4bVar.Y1(j);
                return;
            case 8:
                v4bVar.U1(j);
                return;
            case 9:
                v4bVar.Y1(j);
                return;
            case 10:
                v4bVar.U1(j);
                return;
            case 11:
                v4bVar.Y1(j);
                return;
            default:
                v4bVar.U1(j);
                return;
        }
    }
}
