package defpackage;
public final class npa implements Runnable {
    public final byte a;
    public final nsa b;
    public final int c;

    public npa(nsa nsaVar, int i, byte b) {
        this.a = b;
        this.b = nsaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                nsaVar.b1(i, nsaVar.c1, nsaVar.k1);
                return;
            case 1:
                nsaVar.u1(i, false);
                return;
            case 2:
                nsaVar.v1(i);
                return;
            case 3:
                nsaVar.c1(i, nsaVar.c1, nsaVar.k1);
                return;
            default:
                nsaVar.v1(i);
                return;
        }
    }
}
