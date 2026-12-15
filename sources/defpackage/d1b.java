package defpackage;
public final class d1b implements Runnable {
    public final byte a;
    public final t4b b;
    public final long c;

    public d1b(t4b t4bVar, long j, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                t4bVar.V1(j);
                return;
            case 1:
                t4bVar.V1(j);
                return;
            case 2:
                b1b b1bVar = t4bVar.s3;
                t4bVar.w2(1, true, null);
                if (j > 0) {
                    bm.r(b1bVar);
                    bm.f3(b1bVar);
                    return;
                }
                return;
            case 3:
                t4bVar.V1(j);
                return;
            case 4:
                t4bVar.V1(j);
                return;
            case 5:
                t4bVar.R1(j);
                return;
            case 6:
                z8b z8bVar = new z8b(t4bVar.getContext(), t4bVar.H0, this.c, 10, null, new bra(t4bVar, new boolean[]{false}, (byte) 16), 0L);
                z8bVar.setOnDismissListener(new j2b(t4bVar, (byte) 0));
                z8bVar.show();
                return;
            case 7:
                t4bVar.V1(j);
                return;
            case 8:
                t4bVar.R1(j);
                return;
            case 9:
                t4bVar.V1(j);
                return;
            case 10:
                t4bVar.R1(j);
                return;
            case 11:
                t4bVar.V1(j);
                return;
            default:
                t4bVar.R1(j);
                return;
        }
    }
}
