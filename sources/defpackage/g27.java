package defpackage;
public final class g27 implements Runnable {
    public final byte a;
    public final m27 b;
    public final tl8 c;

    public g27(m27 m27Var, tl8 tl8Var, byte b) {
        this.a = b;
        this.b = m27Var;
        this.c = tl8Var;
    }

    @Override
    public final void run() {
        wxb wxbVar;
        byte b = this.a;
        tl8 tl8Var = this.c;
        m27 m27Var = this.b;
        switch (b) {
            case 0:
                m27Var.p.T(m27Var.f0(tl8Var));
                x70 x70Var = m27Var.l;
                if (tl8Var.q().a(17)) {
                    wxbVar = tl8Var.y0();
                } else {
                    wxbVar = wxb.a;
                }
                x70Var.w(wxbVar);
                return;
            default:
                m27Var.p.T(m27Var.f0(tl8Var));
                return;
        }
    }
}
