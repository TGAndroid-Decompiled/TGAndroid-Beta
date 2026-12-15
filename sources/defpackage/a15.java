package defpackage;
public final class a15 implements Runnable {
    public final byte a;
    public final j15 b;

    public a15(j15 j15Var, byte b) {
        this.a = b;
        this.b = j15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j15 j15Var = this.b;
        switch (b) {
            case 0:
                j15Var.n.setVisibility(8);
                return;
            case 1:
                if (!j15Var.B) {
                    j15Var.o.setVisibility(8);
                    return;
                }
                return;
            case 2:
                j15Var.b.presentFragment(new k9b());
                return;
            case 3:
                j15Var.b.presentFragment(new yrb());
                return;
            case 4:
                if (!j15Var.A) {
                    j15Var.i.setVisibility(8);
                }
                j15Var.f.a.z0();
                return;
            default:
                j15Var.f();
                return;
        }
    }
}
