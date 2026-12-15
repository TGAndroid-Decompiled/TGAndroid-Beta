package defpackage;
public final class f1b implements Runnable {
    public final byte a;
    public final v4b b;
    public final long c;

    public f1b(v4b v4bVar, long j, byte b) {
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
                v4bVar.V1(j);
                return;
            case 1:
                v4bVar.V1(j);
                return;
            case 2:
                d1b d1bVar = v4bVar.s3;
                v4bVar.w2(1, true, null);
                if (j > 0) {
                    bm.r(d1bVar);
                    bm.f3(d1bVar);
                    return;
                }
                return;
            case 3:
                v4bVar.V1(j);
                return;
            case 4:
                v4bVar.V1(j);
                return;
            case 5:
                v4bVar.R1(j);
                return;
            case 6:
                b9b b9bVar = new b9b(v4bVar.getContext(), v4bVar.H0, this.c, 10, null, new dra(v4bVar, new boolean[]{false}, (byte) 16), 0L);
                b9bVar.setOnDismissListener(new l2b(v4bVar, (byte) 0));
                b9bVar.show();
                return;
            case 7:
                v4bVar.V1(j);
                return;
            case 8:
                v4bVar.R1(j);
                return;
            case 9:
                v4bVar.V1(j);
                return;
            case 10:
                v4bVar.R1(j);
                return;
            case 11:
                v4bVar.V1(j);
                return;
            default:
                v4bVar.R1(j);
                return;
        }
    }
}
