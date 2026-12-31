package defpackage;
public final class r72 implements Runnable {
    public final byte a;
    public final zv3 b;

    public r72(zv3 zv3Var, byte b) {
        this.a = b;
        this.b = zv3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zv3 zv3Var = this.b;
        switch (b) {
            case 0:
                yv3 yv3Var = zv3Var.d;
                yv3Var.requestFocus();
                pm.J3(yv3Var);
                return;
            default:
                pm.x1(zv3Var.d);
                return;
        }
    }
}
