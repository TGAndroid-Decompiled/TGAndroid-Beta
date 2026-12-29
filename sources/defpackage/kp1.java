package defpackage;
public final class kp1 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final k2d c;

    public kp1(yv1 yv1Var, k2d k2dVar, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = k2dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k2d k2dVar = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.presentFragment(yv1.ra(k2dVar.id));
                return;
            default:
                yv1Var.Na(k2dVar);
                return;
        }
    }
}
