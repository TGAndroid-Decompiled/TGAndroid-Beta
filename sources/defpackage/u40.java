package defpackage;
public final class u40 implements Runnable {
    public final byte a;
    public final jj2 b;
    public final cl5 c;

    public u40(jj2 jj2Var, cl5 cl5Var, byte b) {
        this.a = b;
        this.b = jj2Var;
        this.c = cl5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cl5 cl5Var = this.c;
        jj2 jj2Var = this.b;
        switch (b) {
            case 0:
                String str = nkc.a;
                lc3 lc3Var = ((v84) ((w40) jj2Var.c)).a.s;
                nk U = lc3Var.U();
                lc3Var.V(U, 1032, new kc3(U, cl5Var, (byte) 7));
                return;
            default:
                String str2 = nkc.a;
                lc3 lc3Var2 = ((v84) ((w40) jj2Var.c)).a.s;
                nk U2 = lc3Var2.U();
                lc3Var2.V(U2, 1031, new hc3(U2, cl5Var, (byte) 20));
                return;
        }
    }
}
