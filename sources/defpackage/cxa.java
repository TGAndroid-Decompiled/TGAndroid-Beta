package defpackage;
public final class cxa implements Runnable {
    public final byte a;
    public final p0b b;
    public final long c;

    public cxa(p0b p0bVar, long j, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                p0bVar.T1(j);
                return;
            case 1:
                p0bVar.T1(j);
                return;
            case 2:
                axa axaVar = p0bVar.o3;
                p0bVar.u2(1, true, null);
                if (j > 0) {
                    ol.r(axaVar);
                    ol.d3(axaVar);
                    return;
                }
                return;
            case 3:
                p0bVar.T1(j);
                return;
            case 4:
                p0bVar.T1(j);
                return;
            case 5:
                u4b u4bVar = new u4b(p0bVar.getContext(), p0bVar.H0, this.c, 10, null, new jca(p0bVar, new boolean[]{false}, (byte) 23), 0L);
                u4bVar.setOnDismissListener(new kya(p0bVar, (byte) 0));
                u4bVar.show();
                return;
            case 6:
                p0bVar.P1(j);
                return;
            case 7:
                p0bVar.T1(j);
                return;
            case 8:
                p0bVar.P1(j);
                return;
            case 9:
                p0bVar.T1(j);
                return;
            case 10:
                p0bVar.P1(j);
                return;
            case 11:
                p0bVar.T1(j);
                return;
            default:
                p0bVar.P1(j);
                return;
        }
    }
}
