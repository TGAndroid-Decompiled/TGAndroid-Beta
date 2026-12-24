package defpackage;
public final class lya implements Runnable {
    public final byte a;
    public final a2b b;
    public final int c;

    public lya(a2b a2bVar, int i, byte b) {
        this.a = b;
        this.b = a2bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        a2b a2bVar = this.b;
        switch (b) {
            case 0:
                a2bVar.a1(i, a2bVar.c1, a2bVar.k1);
                return;
            case 1:
                a2bVar.t1(i, false);
                return;
            case 2:
                a2bVar.u1(i);
                return;
            case 3:
                a2bVar.b1(i, a2bVar.c1, a2bVar.k1);
                return;
            default:
                a2bVar.u1(i);
                return;
        }
    }
}
