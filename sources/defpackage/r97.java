package defpackage;
public final class r97 implements Runnable {
    public final byte a;
    public final aa7 b;

    public r97(aa7 aa7Var, byte b) {
        this.a = b;
        this.b = aa7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aa7 aa7Var = this.b;
        switch (b) {
            case 0:
                boolean z = aa7Var.d0.d.r;
                su suVar = aa7Var.f;
                if (z) {
                    suVar.B0(-suVar.computeVerticalScrollOffset(), 250, pc2.V);
                    return;
                }
                suVar.B0(suVar.computeVerticalScrollRange() - (suVar.computeVerticalScrollExtent() + suVar.computeVerticalScrollOffset()), 250, pc2.V);
                return;
            default:
                aa7Var.g(true, false);
                return;
        }
    }
}
