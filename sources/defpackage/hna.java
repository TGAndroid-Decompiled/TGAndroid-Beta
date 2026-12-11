package defpackage;
public final class hna implements Runnable {
    public final byte a;
    public final era b;
    public final int c;

    public hna(era eraVar, int i, byte b) {
        this.a = b;
        this.b = eraVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        era eraVar = this.b;
        switch (b) {
            case 0:
                eraVar.Y0(i, eraVar.m1, eraVar.y1);
                return;
            case 1:
                eraVar.r1(i, false);
                return;
            case 2:
                eraVar.s1(i);
                return;
            case 3:
                eraVar.Z0(i, eraVar.m1, eraVar.y1);
                return;
            default:
                eraVar.s1(i);
                return;
        }
    }
}
