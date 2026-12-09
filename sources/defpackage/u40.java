package defpackage;
public final class u40 implements Runnable {
    public final byte a;
    public final jj2 b;
    public final dl5 c;

    public u40(jj2 jj2Var, dl5 dl5Var, byte b) {
        this.a = b;
        this.b = jj2Var;
        this.c = dl5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dl5 dl5Var = this.c;
        jj2 jj2Var = this.b;
        switch (b) {
            case 0:
                String str = wkc.a;
                nc3 nc3Var = ((w84) ((w40) jj2Var.c)).a.s;
                ok U = nc3Var.U();
                nc3Var.V(U, 1032, new mc3(U, dl5Var, (byte) 7));
                return;
            default:
                String str2 = wkc.a;
                nc3 nc3Var2 = ((w84) ((w40) jj2Var.c)).a.s;
                ok U2 = nc3Var2.U();
                nc3Var2.V(U2, 1031, new jc3(U2, dl5Var, (byte) 20));
                return;
        }
    }
}
