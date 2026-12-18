package defpackage;
public final class d50 implements Runnable {
    public final byte a;
    public final yk2 b;
    public final ud3 c;

    public d50(yk2 yk2Var, ud3 ud3Var, byte b) {
        this.a = b;
        this.b = yk2Var;
        this.c = ud3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                yk2 yk2Var = this.b;
                ud3 ud3Var = this.c;
                synchronized (ud3Var) {
                }
                String str = ovc.a;
                je3 je3Var = ((pc4) ((h50) yk2Var.c)).a.s;
                pk R = je3Var.R((sb7) je3Var.d.e);
                je3Var.V(R, 1013, new fe3(R, ud3Var, (byte) 19));
                return;
            default:
                yk2 yk2Var2 = this.b;
                ud3 ud3Var2 = this.c;
                String str2 = ovc.a;
                je3 je3Var2 = ((pc4) ((h50) yk2Var2.c)).a.s;
                pk U = je3Var2.U();
                je3Var2.V(U, 1007, new fe3(U, ud3Var2, (byte) 14));
                return;
        }
    }
}
