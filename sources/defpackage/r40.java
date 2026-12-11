package defpackage;
public final class r40 implements Runnable {
    public final byte a;
    public final jj2 b;
    public final Exception c;

    public r40(jj2 jj2Var, Exception exc, byte b) {
        this.a = b;
        this.b = jj2Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        jj2 jj2Var = this.b;
        switch (b) {
            case 0:
                String str = nkc.a;
                lc3 lc3Var = ((v84) ((w40) jj2Var.c)).a.s;
                nk U = lc3Var.U();
                lc3Var.V(U, 1029, new hc3(U, exc, (byte) 5));
                return;
            default:
                String str2 = nkc.a;
                lc3 lc3Var2 = ((v84) ((w40) jj2Var.c)).a.s;
                nk U2 = lc3Var2.U();
                lc3Var2.V(U2, 1014, new hc3(U2, exc, (byte) 27));
                return;
        }
    }
}
