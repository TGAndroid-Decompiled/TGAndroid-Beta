package defpackage;
public final class sm4 implements Runnable {
    public final byte a;
    public final zm4 b;

    public sm4(zm4 zm4Var, byte b) {
        this.a = b;
        this.b = zm4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zm4 zm4Var = this.b;
        switch (b) {
            case 0:
                zm4Var.t();
                if (zm4Var.b.i()) {
                    hl.e3(this, 500L);
                    return;
                }
                return;
            default:
                if (zm4Var.b.G()) {
                    hl.e3(this, 1500L);
                    return;
                }
                zm4Var.x = false;
                zm4Var.q(false);
                zm4Var.z = false;
                return;
        }
    }
}
