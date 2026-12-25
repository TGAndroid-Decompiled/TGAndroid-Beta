package defpackage;
public final class di7 implements Runnable {
    public final byte a;
    public final mi7 b;

    public di7(mi7 mi7Var, byte b) {
        this.a = b;
        this.b = mi7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mi7 mi7Var = this.b;
        switch (b) {
            case 0:
                boolean z = mi7Var.g0.d.r;
                ew ewVar = mi7Var.f;
                if (z) {
                    ewVar.D0(-ewVar.computeVerticalScrollOffset(), 250, ff2.V);
                    return;
                }
                ewVar.D0(ewVar.computeVerticalScrollRange() - (ewVar.computeVerticalScrollExtent() + ewVar.computeVerticalScrollOffset()), 250, ff2.V);
                return;
            default:
                mi7Var.g(true, false);
                return;
        }
    }
}
