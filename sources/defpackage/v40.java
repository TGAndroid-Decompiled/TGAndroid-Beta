package defpackage;
public final class v40 implements Runnable {
    public final byte a;
    public final vj2 b;
    public final nm5 c;

    public v40(vj2 vj2Var, nm5 nm5Var, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = nm5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nm5 nm5Var = this.c;
        vj2 vj2Var = this.b;
        switch (b) {
            case 0:
                String str = spc.a;
                uc3 uc3Var = ((j94) ((x40) vj2Var.c)).a.s;
                ok U = uc3Var.U();
                uc3Var.V(U, 1032, new tc3(U, nm5Var, (byte) 7));
                return;
            default:
                String str2 = spc.a;
                uc3 uc3Var2 = ((j94) ((x40) vj2Var.c)).a.s;
                ok U2 = uc3Var2.U();
                uc3Var2.V(U2, 1031, new qc3(U2, nm5Var, (byte) 20));
                return;
        }
    }
}
