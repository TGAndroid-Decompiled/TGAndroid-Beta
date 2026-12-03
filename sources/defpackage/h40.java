package defpackage;
public final class h40 implements Runnable {
    public final byte a;
    public final bj2 b;
    public final Exception c;

    public h40(bj2 bj2Var, Exception exc, byte b) {
        this.a = b;
        this.b = bj2Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        bj2 bj2Var = this.b;
        switch (b) {
            case 0:
                String str = hic.a;
                ec3 ec3Var = ((p84) ((m40) bj2Var.c)).a.s;
                ck U = ec3Var.U();
                ec3Var.V(U, 1029, new ac3(U, exc, (byte) 5));
                return;
            default:
                String str2 = hic.a;
                ec3 ec3Var2 = ((p84) ((m40) bj2Var.c)).a.s;
                ck U2 = ec3Var2.U();
                ec3Var2.V(U2, 1014, new ac3(U2, exc, (byte) 27));
                return;
        }
    }
}
