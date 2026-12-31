package defpackage;
public final class bja implements Runnable {
    public final byte a;
    public final tla b;
    public final int c;

    public bja(tla tlaVar, int i, byte b) {
        this.a = b;
        this.b = tlaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tla tlaVar = this.b;
        switch (b) {
            case 0:
                tlaVar.b1(i, tlaVar.c1, tlaVar.k1);
                return;
            case 1:
                tlaVar.u1(i, false);
                return;
            case 2:
                tlaVar.v1(i);
                return;
            case 3:
                tlaVar.c1(i, tlaVar.c1, tlaVar.k1);
                return;
            default:
                tlaVar.v1(i);
                return;
        }
    }
}
