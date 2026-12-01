package defpackage;
public final class r08 implements Runnable {
    public final byte a;
    public final m18 b;
    public final ju9 c;

    public r08(m18 m18Var, ju9 ju9Var, byte b) {
        this.a = b;
        this.b = m18Var;
        this.c = ju9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ju9 ju9Var = this.c;
        m18 m18Var = this.b;
        switch (b) {
            case 0:
                m18Var.C0(ju9Var, true);
                return;
            default:
                m18Var.B0(ju9Var);
                return;
        }
    }
}
