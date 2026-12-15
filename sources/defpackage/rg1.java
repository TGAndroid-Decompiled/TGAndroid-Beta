package defpackage;
public final class rg1 implements Runnable {
    public final byte a;
    public final ih1 b;

    public rg1(ih1 ih1Var, byte b) {
        this.a = b;
        this.b = ih1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ih1 ih1Var = this.b;
        switch (b) {
            case 0:
                ih1Var.I0 = Integer.MAX_VALUE;
                ih1Var.j1();
                ih1Var.J0 = null;
                return;
            case 1:
                ih1Var.b1(false);
                ih1Var.F.f();
                return;
            default:
                ih1Var.a1();
                return;
        }
    }
}
