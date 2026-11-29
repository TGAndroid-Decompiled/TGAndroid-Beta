package defpackage;
public final class eia implements Runnable {
    public final byte a;
    public final zla b;
    public final int c;

    public eia(zla zlaVar, int i, byte b) {
        this.a = b;
        this.b = zlaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zla zlaVar = this.b;
        switch (b) {
            case 0:
                zlaVar.U0(i, zlaVar.m1, zlaVar.y1);
                return;
            case 1:
                zlaVar.n1(i, false);
                return;
            case 2:
                zlaVar.o1(i);
                return;
            case 3:
                zlaVar.V0(i, zlaVar.m1, zlaVar.y1);
                return;
            default:
                zlaVar.o1(i);
                return;
        }
    }
}
