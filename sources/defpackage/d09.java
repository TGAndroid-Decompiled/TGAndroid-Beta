package defpackage;
public final class d09 implements Runnable {
    public final byte a;
    public final h09 b;

    public d09(h09 h09Var, byte b) {
        this.a = b;
        this.b = h09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h09 h09Var = this.b;
        switch (b) {
            case 0:
                if (!h09Var.T && !h09Var.S) {
                    h09Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!h09Var.T && !h09Var.S) {
                    fl0.d(h09Var.F, h09Var.h);
                    h09Var.G.d();
                    lwc lwcVar = h09Var.r;
                    d09 d09Var = new d09(h09Var, (byte) 0);
                    fwc fwcVar = lwcVar.E;
                    if (fwcVar != null) {
                        if (fwcVar.b != null) {
                            d09Var.run();
                            return;
                        } else {
                            fwcVar.d = d09Var;
                            return;
                        }
                    }
                    d09Var.run();
                    return;
                }
                return;
        }
    }
}
