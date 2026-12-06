package defpackage;
public final class snc implements Runnable {
    public final byte a;
    public final bec b;
    public final tb3 c;

    public snc(bec becVar, tb3 tb3Var, byte b) {
        this.a = b;
        this.b = becVar;
        this.c = tb3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bec becVar = this.b;
                tb3 tb3Var = this.c;
                String str = dkc.a;
                ic3 ic3Var = ((s84) ((tnc) becVar.c)).a.s;
                ik U = ic3Var.U();
                ic3Var.V(U, 1015, new ec3(U, tb3Var, (byte) 24));
                return;
            default:
                bec becVar2 = this.b;
                tb3 tb3Var2 = this.c;
                synchronized (tb3Var2) {
                }
                String str2 = dkc.a;
                x84 x84Var = ((s84) ((tnc) becVar2.c)).a;
                ic3 ic3Var2 = x84Var.s;
                ik R = ic3Var2.R((j47) ic3Var2.d.e);
                ic3Var2.V(R, 1020, new yv2(R, tb3Var2, (byte) 16));
                x84Var.S = null;
                return;
        }
    }
}
