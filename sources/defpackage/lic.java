package defpackage;
public final class lic implements Runnable {
    public final byte a;
    public final z9b b;
    public final y93 c;

    public lic(z9b z9bVar, y93 y93Var, byte b) {
        this.a = b;
        this.b = z9bVar;
        this.c = y93Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                z9b z9bVar = this.b;
                y93 y93Var = this.c;
                String str = xec.a;
                na3 na3Var = ((w64) ((mic) z9bVar.c)).a.s;
                tj U = na3Var.U();
                na3Var.V(U, 1015, new ja3(U, y93Var, (byte) 22));
                return;
            default:
                z9b z9bVar2 = this.b;
                y93 y93Var2 = this.c;
                synchronized (y93Var2) {
                }
                String str2 = xec.a;
                b74 b74Var = ((w64) ((mic) z9bVar2.c)).a;
                na3 na3Var2 = b74Var.s;
                tj R = na3Var2.R((z07) na3Var2.d.e);
                na3Var2.V(R, 1020, new qt2(R, y93Var2, (byte) 17));
                b74Var.S = null;
                return;
        }
    }
}
