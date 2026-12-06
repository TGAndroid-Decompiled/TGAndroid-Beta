package defpackage;
public final class sma implements Runnable {
    public final byte a;
    public final oqa b;
    public final int c;

    public sma(oqa oqaVar, int i, byte b) {
        this.a = b;
        this.b = oqaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        oqa oqaVar = this.b;
        switch (b) {
            case 0:
                oqaVar.Y0(i, oqaVar.m1, oqaVar.y1);
                return;
            case 1:
                oqaVar.r1(i, false);
                return;
            case 2:
                oqaVar.s1(i);
                return;
            case 3:
                oqaVar.Z0(i, oqaVar.m1, oqaVar.y1);
                return;
            default:
                oqaVar.s1(i);
                return;
        }
    }
}
