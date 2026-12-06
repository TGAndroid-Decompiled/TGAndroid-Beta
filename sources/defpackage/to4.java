package defpackage;
public final class to4 implements Runnable {
    public final byte a;
    public final ap4 b;

    public to4(ap4 ap4Var, byte b) {
        this.a = b;
        this.b = ap4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ap4 ap4Var = this.b;
        switch (b) {
            case 0:
                ap4Var.t();
                if (ap4Var.b.g()) {
                    ul.f3(this, 500L);
                    return;
                }
                return;
            default:
                if (ap4Var.b.K()) {
                    ul.f3(this, 1500L);
                    return;
                }
                ap4Var.x = false;
                ap4Var.q(false);
                ap4Var.z = false;
                return;
        }
    }
}
