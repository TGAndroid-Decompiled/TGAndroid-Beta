package defpackage;
public final class d51 implements Runnable {
    public final byte a;
    public final k51 b;

    public d51(k51 k51Var, byte b) {
        this.a = b;
        this.b = k51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k51 k51Var = this.b;
        switch (b) {
            case 0:
                k51Var.j0();
                return;
            case 1:
                k51Var.n0();
                return;
            default:
                d51 d51Var = k51Var.e;
                ul.r(d51Var);
                ul.f3(d51Var, 5000L);
                return;
        }
    }
}
