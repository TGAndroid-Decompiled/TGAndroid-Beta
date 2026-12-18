package defpackage;
public final class m0d implements Runnable {
    public final byte a;
    public final iga b;
    public final ud3 c;

    public m0d(iga igaVar, ud3 ud3Var, byte b) {
        this.a = b;
        this.b = igaVar;
        this.c = ud3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                iga igaVar = this.b;
                ud3 ud3Var = this.c;
                String str = ovc.a;
                je3 je3Var = ((pc4) ((n0d) igaVar.c)).a.s;
                pk U = je3Var.U();
                je3Var.V(U, 1015, new fe3(U, ud3Var, (byte) 28));
                return;
            default:
                iga igaVar2 = this.b;
                ud3 ud3Var2 = this.c;
                synchronized (ud3Var2) {
                }
                String str2 = ovc.a;
                vc4 vc4Var = ((pc4) ((n0d) igaVar2.c)).a;
                je3 je3Var2 = vc4Var.s;
                pk R = je3Var2.R((sb7) je3Var2.d.e);
                je3Var2.V(R, 1020, new lz2(R, ud3Var2, (byte) 15));
                vc4Var.S = null;
                return;
        }
    }
}
