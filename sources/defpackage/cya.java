package defpackage;
public final class cya implements Runnable {
    public final byte a;
    public final s1b b;
    public final int c;

    public cya(s1b s1bVar, int i, byte b) {
        this.a = b;
        this.b = s1bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        s1b s1bVar = this.b;
        switch (b) {
            case 0:
                s1bVar.a1(i, s1bVar.c1, s1bVar.k1);
                return;
            case 1:
                s1bVar.t1(i, false);
                return;
            case 2:
                s1bVar.u1(i);
                return;
            case 3:
                s1bVar.b1(i, s1bVar.c1, s1bVar.k1);
                return;
            default:
                s1bVar.u1(i);
                return;
        }
    }
}
