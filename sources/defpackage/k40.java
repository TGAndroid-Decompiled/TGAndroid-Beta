package defpackage;
public final class k40 implements Runnable {
    public final byte a;
    public final bj2 b;
    public final lj5 c;

    public k40(bj2 bj2Var, lj5 lj5Var, byte b) {
        this.a = b;
        this.b = bj2Var;
        this.c = lj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lj5 lj5Var = this.c;
        bj2 bj2Var = this.b;
        switch (b) {
            case 0:
                String str = hic.a;
                ec3 ec3Var = ((p84) ((m40) bj2Var.c)).a.s;
                ck U = ec3Var.U();
                ec3Var.V(U, 1032, new dc3(U, lj5Var, (byte) 7));
                return;
            default:
                String str2 = hic.a;
                ec3 ec3Var2 = ((p84) ((m40) bj2Var.c)).a.s;
                ck U2 = ec3Var2.U();
                ec3Var2.V(U2, 1031, new ac3(U2, lj5Var, (byte) 20));
                return;
        }
    }
}
