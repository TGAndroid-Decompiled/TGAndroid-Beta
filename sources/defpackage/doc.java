package defpackage;
public final class doc implements Runnable {
    public final byte a;
    public final qec b;
    public final wb3 c;

    public doc(qec qecVar, wb3 wb3Var, byte b) {
        this.a = b;
        this.b = qecVar;
        this.c = wb3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qec qecVar = this.b;
                wb3 wb3Var = this.c;
                String str = nkc.a;
                lc3 lc3Var = ((v84) ((eoc) qecVar.c)).a.s;
                nk U = lc3Var.U();
                lc3Var.V(U, 1015, new hc3(U, wb3Var, (byte) 24));
                return;
            default:
                qec qecVar2 = this.b;
                wb3 wb3Var2 = this.c;
                synchronized (wb3Var2) {
                }
                String str2 = nkc.a;
                a94 a94Var = ((v84) ((eoc) qecVar2.c)).a;
                lc3 lc3Var2 = a94Var.s;
                nk R = lc3Var2.R((b57) lc3Var2.d.e);
                lc3Var2.V(R, 1020, new lv2(R, wb3Var2, (byte) 17));
                a94Var.S = null;
                return;
        }
    }
}
