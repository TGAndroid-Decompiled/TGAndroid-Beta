package defpackage;
public final class s40 implements Runnable {
    public final byte a;
    public final jj2 b;
    public final wb3 c;

    public s40(jj2 jj2Var, wb3 wb3Var, byte b) {
        this.a = b;
        this.b = jj2Var;
        this.c = wb3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                jj2 jj2Var = this.b;
                wb3 wb3Var = this.c;
                synchronized (wb3Var) {
                }
                String str = nkc.a;
                lc3 lc3Var = ((v84) ((w40) jj2Var.c)).a.s;
                nk R = lc3Var.R((b57) lc3Var.d.e);
                lc3Var.V(R, 1013, new hc3(R, wb3Var, (byte) 15));
                return;
            default:
                jj2 jj2Var2 = this.b;
                wb3 wb3Var2 = this.c;
                String str2 = nkc.a;
                lc3 lc3Var2 = ((v84) ((w40) jj2Var2.c)).a.s;
                nk U = lc3Var2.U();
                lc3Var2.V(U, 1007, new hc3(U, wb3Var2, (byte) 10));
                return;
        }
    }
}
