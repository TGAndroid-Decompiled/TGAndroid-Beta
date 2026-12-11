package defpackage;
public final class ob7 implements Runnable {
    public final byte a;
    public final dc7 b;

    public ob7(dc7 dc7Var, byte b) {
        this.a = b;
        this.b = dc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dc7 dc7Var = this.b;
        switch (b) {
            case 0:
                dc7Var.l();
                return;
            case 1:
                dc7Var.getClass();
                pxa.f(false);
                pxa pxaVar = dc7Var.i0;
                if (pxaVar != null) {
                    pxaVar.b(dc7Var.F);
                }
                am.f3(new ob7(dc7Var, (byte) 0));
                return;
            case 2:
                pxa.f(false);
                pxa pxaVar2 = dc7Var.i0;
                if (pxaVar2 != null) {
                    pxaVar2.b(dc7Var.F);
                }
                am.f3(new ob7(dc7Var, (byte) 3));
                return;
            default:
                dc7Var.k();
                return;
        }
    }
}
