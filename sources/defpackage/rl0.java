package defpackage;
public final class rl0 implements omf {
    public final byte a;
    public final tl0 b;

    public rl0(tl0 tl0Var, byte b) {
        this.a = b;
        this.b = tl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tl0 tl0Var = this.b;
        switch (b) {
            case 0:
                if (tl0Var.d.isEmpty()) {
                    wd3 wd3Var = tl0Var.h;
                    wd3Var.getClass();
                    wd3Var.b();
                    y93.c();
                    return;
                }
                tl0Var.s = true;
                return;
            case 1:
                tl0Var.r++;
                tl0Var.u();
                return;
            default:
                t25 t25Var = tl0Var.n;
                if (t25Var != null) {
                    t25Var.a();
                }
                tl0Var.d.clear();
                return;
        }
    }
}
