package defpackage;
public final class eka implements Runnable {
    public final byte a;
    public final coa b;
    public final int c;

    public eka(coa coaVar, int i, byte b) {
        this.a = b;
        this.b = coaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        coa coaVar = this.b;
        switch (b) {
            case 0:
                coaVar.U0(i, coaVar.m1, coaVar.y1);
                return;
            case 1:
                coaVar.n1(i, false);
                return;
            case 2:
                coaVar.o1(i);
                return;
            case 3:
                coaVar.V0(i, coaVar.m1, coaVar.y1);
                return;
            default:
                coaVar.o1(i);
                return;
        }
    }
}
