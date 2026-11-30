package defpackage;
public final class m30 implements Runnable {
    public final byte a;
    public final th2 b;
    public final og5 c;

    public m30(th2 th2Var, og5 og5Var, byte b) {
        this.a = b;
        this.b = th2Var;
        this.c = og5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        og5 og5Var = this.c;
        th2 th2Var = this.b;
        switch (b) {
            case 0:
                String str = xec.a;
                na3 na3Var = ((w64) ((o30) th2Var.c)).a.s;
                tj U = na3Var.U();
                na3Var.V(U, 1032, new ma3(U, og5Var, (byte) 5));
                return;
            default:
                String str2 = xec.a;
                na3 na3Var2 = ((w64) ((o30) th2Var.c)).a.s;
                tj U2 = na3Var2.U();
                na3Var2.V(U2, 1031, new ja3(U2, og5Var, (byte) 18));
                return;
        }
    }
}
