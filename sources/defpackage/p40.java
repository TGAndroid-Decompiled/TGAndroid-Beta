package defpackage;
public final class p40 implements Runnable {
    public final byte a;
    public final fj2 b;
    public final zj5 c;

    public p40(fj2 fj2Var, zj5 zj5Var, byte b) {
        this.a = b;
        this.b = fj2Var;
        this.c = zj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zj5 zj5Var = this.c;
        fj2 fj2Var = this.b;
        switch (b) {
            case 0:
                String str = dkc.a;
                ic3 ic3Var = ((s84) ((r40) fj2Var.c)).a.s;
                ik U = ic3Var.U();
                ic3Var.V(U, 1032, new hc3(U, zj5Var, (byte) 7));
                return;
            default:
                String str2 = dkc.a;
                ic3 ic3Var2 = ((s84) ((r40) fj2Var.c)).a.s;
                ik U2 = ic3Var2.U();
                ic3Var2.V(U2, 1031, new ec3(U2, zj5Var, (byte) 20));
                return;
        }
    }
}
