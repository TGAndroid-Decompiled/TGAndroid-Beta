package defpackage;
public final class f51 implements Runnable {
    public final byte a;
    public final m51 b;

    public f51(m51 m51Var, byte b) {
        this.a = b;
        this.b = m51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m51 m51Var = this.b;
        switch (b) {
            case 0:
                m51Var.j0();
                return;
            case 1:
                m51Var.n0();
                return;
            default:
                f51 f51Var = m51Var.e;
                bm.r(f51Var);
                bm.h3(f51Var, 5000L);
                return;
        }
    }
}
