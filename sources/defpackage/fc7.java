package defpackage;
public final class fc7 implements Runnable {
    public final byte a;
    public final vc7 b;

    public fc7(vc7 vc7Var, byte b) {
        this.a = b;
        this.b = vc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vc7 vc7Var = this.b;
        switch (b) {
            case 0:
                vc7Var.l();
                return;
            case 1:
                vc7Var.getClass();
                oxa.f(false);
                oxa oxaVar = vc7Var.l0;
                if (oxaVar != null) {
                    oxaVar.b(vc7Var.I);
                }
                nm.h3(new fc7(vc7Var, (byte) 0));
                return;
            case 2:
                oxa.f(false);
                oxa oxaVar2 = vc7Var.l0;
                if (oxaVar2 != null) {
                    oxaVar2.b(vc7Var.I);
                }
                nm.h3(new fc7(vc7Var, (byte) 3));
                return;
            default:
                vc7Var.k();
                return;
        }
    }
}
