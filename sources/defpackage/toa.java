package defpackage;
public final class toa implements Runnable {
    public final byte a;
    public final qsa b;
    public final int c;

    public toa(qsa qsaVar, int i, byte b) {
        this.a = b;
        this.b = qsaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qsa qsaVar = this.b;
        switch (b) {
            case 0:
                qsaVar.Y0(i, qsaVar.m1, qsaVar.y1);
                return;
            case 1:
                qsaVar.r1(i, false);
                return;
            case 2:
                qsaVar.s1(i);
                return;
            case 3:
                qsaVar.Z0(i, qsaVar.m1, qsaVar.y1);
                return;
            default:
                qsaVar.s1(i);
                return;
        }
    }
}
