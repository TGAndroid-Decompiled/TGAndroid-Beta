package defpackage;
public final class c50 implements Runnable {
    public final byte a;
    public final yk2 b;
    public final Exception c;

    public c50(yk2 yk2Var, Exception exc, byte b) {
        this.a = b;
        this.b = yk2Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        yk2 yk2Var = this.b;
        switch (b) {
            case 0:
                String str = ovc.a;
                je3 je3Var = ((pc4) ((h50) yk2Var.c)).a.s;
                pk U = je3Var.U();
                je3Var.V(U, 1029, new fe3(U, exc, (byte) 9));
                return;
            default:
                String str2 = ovc.a;
                je3 je3Var2 = ((pc4) ((h50) yk2Var.c)).a.s;
                pk U2 = je3Var2.U();
                je3Var2.V(U2, 1014, new ie3(U2, exc, (byte) 1));
                return;
        }
    }
}
