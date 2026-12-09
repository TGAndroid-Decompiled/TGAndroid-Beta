package defpackage;
public final class s40 implements Runnable {
    public final byte a;
    public final jj2 b;
    public final yb3 c;

    public s40(jj2 jj2Var, yb3 yb3Var, byte b) {
        this.a = b;
        this.b = jj2Var;
        this.c = yb3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                jj2 jj2Var = this.b;
                yb3 yb3Var = this.c;
                synchronized (yb3Var) {
                }
                String str = wkc.a;
                nc3 nc3Var = ((w84) ((w40) jj2Var.c)).a.s;
                ok R = nc3Var.R((n57) nc3Var.d.e);
                nc3Var.V(R, 1013, new jc3(R, yb3Var, (byte) 15));
                return;
            default:
                jj2 jj2Var2 = this.b;
                yb3 yb3Var2 = this.c;
                String str2 = wkc.a;
                nc3 nc3Var2 = ((w84) ((w40) jj2Var2.c)).a.s;
                ok U = nc3Var2.U();
                nc3Var2.V(U, 1007, new jc3(U, yb3Var2, (byte) 10));
                return;
        }
    }
}
