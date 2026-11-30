package defpackage;
public final class cja implements Runnable {
    public final byte a;
    public final yma b;
    public final int c;

    public cja(yma ymaVar, int i, byte b) {
        this.a = b;
        this.b = ymaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yma ymaVar = this.b;
        switch (b) {
            case 0:
                ymaVar.U0(i, ymaVar.m1, ymaVar.y1);
                return;
            case 1:
                ymaVar.n1(i, false);
                return;
            case 2:
                ymaVar.o1(i);
                return;
            case 3:
                ymaVar.V0(i, ymaVar.m1, ymaVar.y1);
                return;
            default:
                ymaVar.o1(i);
                return;
        }
    }
}
