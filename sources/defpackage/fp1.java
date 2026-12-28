package defpackage;
public final class fp1 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final qzc c;

    public fp1(yv1 yv1Var, qzc qzcVar, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = qzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qzc qzcVar = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.presentFragment(yv1.ra(qzcVar.id));
                return;
            default:
                yv1Var.Na(qzcVar);
                return;
        }
    }
}
