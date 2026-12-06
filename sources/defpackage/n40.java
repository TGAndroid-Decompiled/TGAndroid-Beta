package defpackage;
public final class n40 implements Runnable {
    public final byte a;
    public final fj2 b;
    public final tb3 c;

    public n40(fj2 fj2Var, tb3 tb3Var, byte b) {
        this.a = b;
        this.b = fj2Var;
        this.c = tb3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                fj2 fj2Var = this.b;
                tb3 tb3Var = this.c;
                synchronized (tb3Var) {
                }
                String str = dkc.a;
                ic3 ic3Var = ((s84) ((r40) fj2Var.c)).a.s;
                ik R = ic3Var.R((j47) ic3Var.d.e);
                ic3Var.V(R, 1013, new ec3(R, tb3Var, (byte) 15));
                return;
            default:
                fj2 fj2Var2 = this.b;
                tb3 tb3Var2 = this.c;
                String str2 = dkc.a;
                ic3 ic3Var2 = ((s84) ((r40) fj2Var2.c)).a.s;
                ik U = ic3Var2.U();
                ic3Var2.V(U, 1007, new ec3(U, tb3Var2, (byte) 10));
                return;
        }
    }
}
