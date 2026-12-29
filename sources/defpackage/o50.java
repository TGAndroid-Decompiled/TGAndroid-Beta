package defpackage;
public final class o50 implements Runnable {
    public final byte a;
    public final c57 b;
    public final ach c;

    public o50(c57 c57Var, ach achVar, byte b) {
        this.a = b;
        this.b = c57Var;
        this.c = achVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ach achVar = this.c;
        c57 c57Var = this.b;
        switch (b) {
            case 0:
                String str = lbf.a;
                jc3 jc3Var = ((z94) ((q50) c57Var.c)).a.s;
                al U = jc3Var.U();
                jc3Var.V(U, 1032, new ic3(U, achVar, (byte) 11));
                return;
            default:
                String str2 = lbf.a;
                jc3 jc3Var2 = ((z94) ((q50) c57Var.c)).a.s;
                al U2 = jc3Var2.U();
                jc3Var2.V(U2, 1031, new fc3(U2, achVar, (byte) 24));
                return;
        }
    }
}
