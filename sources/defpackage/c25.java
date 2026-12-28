package defpackage;
public final class c25 implements Runnable {
    public final byte a;
    public final m25 b;

    public c25(m25 m25Var, byte b) {
        this.a = b;
        this.b = m25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m25 m25Var = this.b;
        switch (b) {
            case 0:
                m25Var.n.setVisibility(8);
                return;
            case 1:
                if (!m25Var.B) {
                    m25Var.o.setVisibility(8);
                    return;
                }
                return;
            case 2:
                m25Var.b.presentFragment(new s7b());
                return;
            case 3:
                m25Var.b.presentFragment(new ade());
                return;
            case 4:
                if (!m25Var.A) {
                    m25Var.i.setVisibility(8);
                }
                ((ol9) m25Var.f.b).F0();
                return;
            default:
                m25Var.f();
                return;
        }
    }
}
