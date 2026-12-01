package defpackage;
public final class hka implements Runnable {
    public final byte a;
    public final eoa b;
    public final int c;

    public hka(eoa eoaVar, int i, byte b) {
        this.a = b;
        this.b = eoaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        eoa eoaVar = this.b;
        switch (b) {
            case 0:
                eoaVar.U0(i, eoaVar.m1, eoaVar.y1);
                return;
            case 1:
                eoaVar.n1(i, false);
                return;
            case 2:
                eoaVar.o1(i);
                return;
            case 3:
                eoaVar.V0(i, eoaVar.m1, eoaVar.y1);
                return;
            default:
                eoaVar.o1(i);
                return;
        }
    }
}
