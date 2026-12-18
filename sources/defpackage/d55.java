package defpackage;
public final class d55 implements Runnable {
    public final byte a;
    public final m55 b;

    public d55(m55 m55Var, byte b) {
        this.a = b;
        this.b = m55Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m55 m55Var = this.b;
        switch (b) {
            case 0:
                m55Var.n.setVisibility(8);
                return;
            case 1:
                if (!m55Var.B) {
                    m55Var.o.setVisibility(8);
                    return;
                }
                return;
            case 2:
                m55Var.b.presentFragment(new fhb());
                return;
            case 3:
                m55Var.b.presentFragment(new c0c());
                return;
            case 4:
                if (!m55Var.A) {
                    m55Var.i.setVisibility(8);
                }
                m55Var.f.a.J0();
                return;
            default:
                m55Var.f();
                return;
        }
    }
}
