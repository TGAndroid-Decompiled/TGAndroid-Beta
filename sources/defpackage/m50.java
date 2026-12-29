package defpackage;
public final class m50 implements Runnable {
    public final byte a;
    public final c57 b;
    public final ub3 c;

    public m50(c57 c57Var, ub3 ub3Var, byte b) {
        this.a = b;
        this.b = c57Var;
        this.c = ub3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c57 c57Var = this.b;
                ub3 ub3Var = this.c;
                synchronized (ub3Var) {
                }
                String str = lbf.a;
                jc3 jc3Var = ((z94) ((q50) c57Var.c)).a.s;
                al R = jc3Var.R((h77) jc3Var.d.e);
                jc3Var.V(R, 1013, new fc3(R, ub3Var, (byte) 19));
                return;
            default:
                c57 c57Var2 = this.b;
                ub3 ub3Var2 = this.c;
                String str2 = lbf.a;
                jc3 jc3Var2 = ((z94) ((q50) c57Var2.c)).a.s;
                al U = jc3Var2.U();
                jc3Var2.V(U, 1007, new fc3(U, ub3Var2, (byte) 14));
                return;
        }
    }
}
