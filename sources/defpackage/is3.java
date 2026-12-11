package defpackage;
public final class is3 implements Runnable {
    public final byte a;
    public final os3 b;

    public is3(os3 os3Var, byte b) {
        this.a = b;
        this.b = os3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        os3 os3Var = this.b;
        switch (b) {
            case 0:
                os3Var.b();
                return;
            case 1:
                os3Var.e = false;
                ls3 ls3Var = os3Var.s;
                if (ls3Var != null) {
                    ls3Var.a(true);
                    os3Var.s = null;
                }
                ns3 ns3Var = os3Var.n;
                if (ns3Var != null) {
                    ns3Var.a();
                }
                os3Var.c = false;
                os3Var.d();
                return;
            default:
                if (os3Var.c && os3Var.r != null) {
                    os3Var.n.b(2131624012, 3500, jh6.N0("VideoConvertFail"));
                    os3Var.c = false;
                    os3Var.d();
                    return;
                }
                return;
        }
    }
}
