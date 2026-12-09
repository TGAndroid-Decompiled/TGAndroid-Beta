package defpackage;
public final class ks3 implements Runnable {
    public final byte a;
    public final qs3 b;

    public ks3(qs3 qs3Var, byte b) {
        this.a = b;
        this.b = qs3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qs3 qs3Var = this.b;
        switch (b) {
            case 0:
                qs3Var.b();
                return;
            case 1:
                qs3Var.e = false;
                ns3 ns3Var = qs3Var.s;
                if (ns3Var != null) {
                    ns3Var.a(true);
                    qs3Var.s = null;
                }
                ps3 ps3Var = qs3Var.n;
                if (ps3Var != null) {
                    ps3Var.a();
                }
                qs3Var.c = false;
                qs3Var.d();
                return;
            default:
                if (qs3Var.c && qs3Var.r != null) {
                    qs3Var.n.b(2131624012, 3500, kh6.N0("VideoConvertFail"));
                    qs3Var.c = false;
                    qs3Var.d();
                    return;
                }
                return;
        }
    }
}
