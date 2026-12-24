package defpackage;
public final class rf1 implements Runnable {
    public final byte a;
    public final sf1 b;

    public rf1(sf1 sf1Var, byte b) {
        this.a = b;
        this.b = sf1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sf1 sf1Var = this.b;
        switch (b) {
            case 0:
                k51 k51Var = sf1Var.a;
                if (k51Var != null) {
                    k51Var.d.requestFocus();
                    bm.I3(sf1Var.a.d);
                    return;
                }
                return;
            default:
                sf1Var.Z();
                return;
        }
    }
}
