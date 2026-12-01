package defpackage;
public final class u30 implements Runnable {
    public final byte a;
    public final ni2 b;
    public final va3 c;

    public u30(ni2 ni2Var, va3 va3Var, byte b) {
        this.a = b;
        this.b = ni2Var;
        this.c = va3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ni2 ni2Var = this.b;
                va3 va3Var = this.c;
                synchronized (va3Var) {
                }
                String str = ghc.a;
                kb3 kb3Var = ((t74) ((y30) ni2Var.c)).a.s;
                tj R = kb3Var.R((y27) kb3Var.d.e);
                kb3Var.V(R, 1013, new gb3(R, va3Var, (byte) 15));
                return;
            default:
                ni2 ni2Var2 = this.b;
                va3 va3Var2 = this.c;
                String str2 = ghc.a;
                kb3 kb3Var2 = ((t74) ((y30) ni2Var2.c)).a.s;
                tj U = kb3Var2.U();
                kb3Var2.V(U, 1007, new gb3(U, va3Var2, (byte) 10));
                return;
        }
    }
}
