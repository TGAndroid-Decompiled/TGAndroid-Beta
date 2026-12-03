package defpackage;
public final class i27 implements Runnable {
    public final byte a;
    public final o27 b;
    public final ul8 c;

    public i27(o27 o27Var, ul8 ul8Var, byte b) {
        this.a = b;
        this.b = o27Var;
        this.c = ul8Var;
    }

    @Override
    public final void run() {
        wxb wxbVar;
        byte b = this.a;
        ul8 ul8Var = this.c;
        o27 o27Var = this.b;
        switch (b) {
            case 0:
                o27Var.p.T(o27Var.f0(ul8Var));
                y70 y70Var = o27Var.l;
                if (ul8Var.q().a(17)) {
                    wxbVar = ul8Var.y0();
                } else {
                    wxbVar = wxb.a;
                }
                y70Var.w(wxbVar);
                return;
            default:
                o27Var.p.T(o27Var.f0(ul8Var));
                return;
        }
    }
}
