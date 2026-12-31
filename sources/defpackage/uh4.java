package defpackage;
public final class uh4 implements Runnable {
    public final byte a;
    public final oh4 b;

    public uh4(oh4 oh4Var, byte b) {
        this.a = b;
        this.b = oh4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oh4 oh4Var = this.b;
        switch (b) {
            case 0:
                oh4Var.b();
                return;
            case 1:
                oh4Var.a();
                return;
            default:
                oxb oxbVar = oh4Var.H;
                switch (oh4Var.I) {
                    case 0:
                        ph4 ph4Var = (ph4) ((i93) oh4Var.J).e;
                        ph4Var.T1.remove(oxbVar);
                        ph4Var.X0();
                        ph4Var.Y0(true);
                        return;
                    default:
                        ((yh4) ((f81) oh4Var.J).f).y0(oxbVar);
                        return;
                }
        }
    }
}
