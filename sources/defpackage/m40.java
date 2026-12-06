package defpackage;
public final class m40 implements Runnable {
    public final byte a;
    public final fj2 b;
    public final Exception c;

    public m40(fj2 fj2Var, Exception exc, byte b) {
        this.a = b;
        this.b = fj2Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        fj2 fj2Var = this.b;
        switch (b) {
            case 0:
                String str = dkc.a;
                ic3 ic3Var = ((s84) ((r40) fj2Var.c)).a.s;
                ik U = ic3Var.U();
                ic3Var.V(U, 1029, new ec3(U, exc, (byte) 5));
                return;
            default:
                String str2 = dkc.a;
                ic3 ic3Var2 = ((s84) ((r40) fj2Var.c)).a.s;
                ik U2 = ic3Var2.U();
                ic3Var2.V(U2, 1014, new ec3(U2, exc, (byte) 27));
                return;
        }
    }
}
