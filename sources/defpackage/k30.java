package defpackage;
public final class k30 implements Runnable {
    public final byte a;
    public final th2 b;
    public final y93 c;

    public k30(th2 th2Var, y93 y93Var, byte b) {
        this.a = b;
        this.b = th2Var;
        this.c = y93Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                th2 th2Var = this.b;
                y93 y93Var = this.c;
                synchronized (y93Var) {
                }
                String str = xec.a;
                na3 na3Var = ((w64) ((o30) th2Var.c)).a.s;
                tj R = na3Var.R((z07) na3Var.d.e);
                na3Var.V(R, 1013, new ja3(R, y93Var, (byte) 13));
                return;
            default:
                th2 th2Var2 = this.b;
                y93 y93Var2 = this.c;
                String str2 = xec.a;
                na3 na3Var2 = ((w64) ((o30) th2Var2.c)).a.s;
                tj U = na3Var2.U();
                na3Var2.V(U, 1007, new ja3(U, y93Var2, (byte) 8));
                return;
        }
    }
}
