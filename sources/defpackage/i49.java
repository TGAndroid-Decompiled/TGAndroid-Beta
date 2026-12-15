package defpackage;
public final class i49 implements Runnable {
    public final byte a;
    public final m49 b;
    public final int c;

    public i49(m49 m49Var, int i, byte b) {
        this.a = b;
        this.b = m49Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        m49 m49Var = this.b;
        switch (b) {
            case 0:
                m49Var.b.f(i, m49Var.d.i(i));
                return;
            default:
                m49Var.b.f(i, m49Var.d.i(i));
                return;
        }
    }
}
