package defpackage;
public final class kxa implements Runnable {
    public final byte a;
    public final a1b b;
    public final int c;

    public kxa(a1b a1bVar, int i, byte b) {
        this.a = b;
        this.b = a1bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        a1b a1bVar = this.b;
        switch (b) {
            case 0:
                a1bVar.a1(i, a1bVar.c1, a1bVar.k1);
                return;
            case 1:
                a1bVar.t1(i, false);
                return;
            case 2:
                a1bVar.u1(i);
                return;
            case 3:
                a1bVar.b1(i, a1bVar.c1, a1bVar.k1);
                return;
            default:
                a1bVar.u1(i);
                return;
        }
    }
}
