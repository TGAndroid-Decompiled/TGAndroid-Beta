package defpackage;
public final class c1b implements Runnable {
    public final byte a;
    public final s4b b;
    public final long c;

    public c1b(s4b s4bVar, long j, byte b) {
        this.a = b;
        this.b = s4bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                s4bVar.V1(j);
                return;
            case 1:
                s4bVar.V1(j);
                return;
            case 2:
                a1b a1bVar = s4bVar.s3;
                s4bVar.w2(1, true, null);
                if (j > 0) {
                    bm.r(a1bVar);
                    bm.f3(a1bVar);
                    return;
                }
                return;
            case 3:
                s4bVar.V1(j);
                return;
            case 4:
                s4bVar.V1(j);
                return;
            case 5:
                s4bVar.R1(j);
                return;
            case 6:
                y8b y8bVar = new y8b(s4bVar.getContext(), s4bVar.H0, this.c, 10, null, new ara(s4bVar, new boolean[]{false}, (byte) 16), 0L);
                y8bVar.setOnDismissListener(new i2b(s4bVar, (byte) 0));
                y8bVar.show();
                return;
            case 7:
                s4bVar.V1(j);
                return;
            case 8:
                s4bVar.R1(j);
                return;
            case 9:
                s4bVar.V1(j);
                return;
            case 10:
                s4bVar.R1(j);
                return;
            case 11:
                s4bVar.V1(j);
                return;
            default:
                s4bVar.R1(j);
                return;
        }
    }
}
