package defpackage;
public final class jo4 implements Runnable {
    public final byte a;
    public final qo4 b;

    public jo4(qo4 qo4Var, byte b) {
        this.a = b;
        this.b = qo4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qo4 qo4Var = this.b;
        switch (b) {
            case 0:
                qo4Var.t();
                if (qo4Var.b.g()) {
                    ol.e3(this, 500L);
                    return;
                }
                return;
            default:
                if (qo4Var.b.D()) {
                    ol.e3(this, 1500L);
                    return;
                }
                qo4Var.x = false;
                qo4Var.q(false);
                qo4Var.z = false;
                return;
        }
    }
}
