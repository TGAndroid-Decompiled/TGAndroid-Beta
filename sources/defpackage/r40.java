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
                String str = wkc.a;
                nc3 nc3Var = ((w84) ((w40) jj2Var.c)).a.s;
                ok U = nc3Var.U();
                nc3Var.V(U, 1029, new jc3(U, exc, (byte) 5));
                return;
            default:
                String str2 = wkc.a;
                nc3 nc3Var2 = ((w84) ((w40) jj2Var.c)).a.s;
                ok U2 = nc3Var2.U();
                nc3Var2.V(U2, 1014, new jc3(U2, exc, (byte) 27));
                return;
        }
    }
}
