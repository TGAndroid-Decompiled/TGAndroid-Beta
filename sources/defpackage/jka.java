package defpackage;
public final class jka implements Runnable {
    public final byte a;
    public final foa b;
    public final int c;

    public jka(foa foaVar, int i, byte b) {
        this.a = b;
        this.b = foaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        foa foaVar = this.b;
        switch (b) {
            case 0:
                foaVar.U0(i, foaVar.m1, foaVar.y1);
                return;
            case 1:
                foaVar.n1(i, false);
                return;
            case 2:
                foaVar.o1(i);
                return;
            case 3:
                foaVar.V0(i, foaVar.m1, foaVar.y1);
                return;
            default:
                foaVar.o1(i);
                return;
        }
    }
}
