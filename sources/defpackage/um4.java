package defpackage;
public final class um4 implements Runnable {
    public final byte a;
    public final an4 b;

    public um4(an4 an4Var, byte b) {
        this.a = b;
        this.b = an4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        an4 an4Var = this.b;
        switch (b) {
            case 0:
                an4Var.t();
                if (an4Var.b.i()) {
                    hm.d3(this, 500L);
                    return;
                }
                return;
            default:
                if (an4Var.b.G()) {
                    hm.d3(this, 1500L);
                    return;
                }
                an4Var.x = false;
                an4Var.q(false);
                an4Var.z = false;
                return;
        }
    }
}
