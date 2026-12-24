package defpackage;
public final class t40 implements Runnable {
    public final byte a;
    public final vj2 b;
    public final fc3 c;

    public t40(vj2 vj2Var, fc3 fc3Var, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = fc3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                vj2 vj2Var = this.b;
                fc3 fc3Var = this.c;
                synchronized (fc3Var) {
                }
                String str = spc.a;
                uc3 uc3Var = ((j94) ((x40) vj2Var.c)).a.s;
                ok R = uc3Var.R((f77) uc3Var.d.e);
                uc3Var.V(R, 1013, new qc3(R, fc3Var, (byte) 15));
                return;
            default:
                vj2 vj2Var2 = this.b;
                fc3 fc3Var2 = this.c;
                String str2 = spc.a;
                uc3 uc3Var2 = ((j94) ((x40) vj2Var2.c)).a.s;
                ok U = uc3Var2.U();
                uc3Var2.V(U, 1007, new qc3(U, fc3Var2, (byte) 10));
                return;
        }
    }
}
