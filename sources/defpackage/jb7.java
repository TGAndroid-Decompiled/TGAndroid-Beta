package defpackage;
public final class jb7 implements Runnable {
    public final byte a;
    public final sb7 b;

    public jb7(sb7 sb7Var, byte b) {
        this.a = b;
        this.b = sb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                boolean z = sb7Var.d0.d.r;
                cv cvVar = sb7Var.f;
                if (z) {
                    cvVar.C0(-cvVar.computeVerticalScrollOffset(), 250, cd2.V);
                    return;
                }
                cvVar.C0(cvVar.computeVerticalScrollRange() - (cvVar.computeVerticalScrollExtent() + cvVar.computeVerticalScrollOffset()), 250, cd2.V);
                return;
            default:
                sb7Var.g(true, false);
                return;
        }
    }
}
