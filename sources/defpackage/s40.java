package defpackage;
public final class s40 implements Runnable {
    public final byte a;
    public final vj2 b;
    public final Exception c;

    public s40(vj2 vj2Var, Exception exc, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        vj2 vj2Var = this.b;
        switch (b) {
            case 0:
                String str = spc.a;
                uc3 uc3Var = ((j94) ((x40) vj2Var.c)).a.s;
                ok U = uc3Var.U();
                uc3Var.V(U, 1029, new qc3(U, exc, (byte) 5));
                return;
            default:
                String str2 = spc.a;
                uc3 uc3Var2 = ((j94) ((x40) vj2Var.c)).a.s;
                ok U2 = uc3Var2.U();
                uc3Var2.V(U2, 1014, new qc3(U2, exc, (byte) 27));
                return;
        }
    }
}
