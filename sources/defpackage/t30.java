package defpackage;
public final class t30 implements Runnable {
    public final byte a;
    public final ni2 b;
    public final Exception c;

    public t30(ni2 ni2Var, Exception exc, byte b) {
        this.a = b;
        this.b = ni2Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        ni2 ni2Var = this.b;
        switch (b) {
            case 0:
                String str = ghc.a;
                kb3 kb3Var = ((t74) ((y30) ni2Var.c)).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1029, new gb3(U, exc, (byte) 5));
                return;
            default:
                String str2 = ghc.a;
                kb3 kb3Var2 = ((t74) ((y30) ni2Var.c)).a.s;
                tj U2 = kb3Var2.U();
                kb3Var2.V(U2, 1014, new gb3(U2, exc, (byte) 27));
                return;
        }
    }
}
