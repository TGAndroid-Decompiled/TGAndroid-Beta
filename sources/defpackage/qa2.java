package defpackage;
public final class qa2 implements Runnable {
    public final byte a;
    public final ra2 b;

    public qa2(ra2 ra2Var, byte b) {
        this.a = b;
        this.b = ra2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ra2 ra2Var = this.b;
        switch (b) {
            case 0:
                ra2Var.y.d.Q = false;
                return;
            default:
                ra2Var.y.d.Q = false;
                return;
        }
    }
}
