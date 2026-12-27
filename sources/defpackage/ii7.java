package defpackage;
public final class ii7 implements Runnable {
    public final byte a;
    public final ri7 b;

    public ii7(ri7 ri7Var, byte b) {
        this.a = b;
        this.b = ri7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ri7 ri7Var = this.b;
        switch (b) {
            case 0:
                boolean z = ri7Var.g0.d.r;
                cw cwVar = ri7Var.f;
                if (z) {
                    cwVar.D0(-cwVar.computeVerticalScrollOffset(), 250, ye2.V);
                    return;
                }
                cwVar.D0(cwVar.computeVerticalScrollRange() - (cwVar.computeVerticalScrollExtent() + cwVar.computeVerticalScrollOffset()), 250, ye2.V);
                return;
            default:
                ri7Var.g(true, false);
                return;
        }
    }
}
