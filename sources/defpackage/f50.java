package defpackage;
public final class f50 implements Runnable {
    public final byte a;
    public final yk2 b;
    public final ewe c;

    public f50(yk2 yk2Var, ewe eweVar, byte b) {
        this.a = b;
        this.b = yk2Var;
        this.c = eweVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ewe eweVar = this.c;
        yk2 yk2Var = this.b;
        switch (b) {
            case 0:
                String str = ovc.a;
                je3 je3Var = ((pc4) ((h50) yk2Var.c)).a.s;
                pk U = je3Var.U();
                je3Var.V(U, 1032, new ie3(U, eweVar, (byte) 11));
                return;
            default:
                String str2 = ovc.a;
                je3 je3Var2 = ((pc4) ((h50) yk2Var.c)).a.s;
                pk U2 = je3Var2.U();
                je3Var2.V(U2, 1031, new fe3(U2, eweVar, (byte) 24));
                return;
        }
    }
}
