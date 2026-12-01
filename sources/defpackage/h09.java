package defpackage;
public final class h09 implements Runnable {
    public final byte a;
    public final l09 b;

    public h09(l09 l09Var, byte b) {
        this.a = b;
        this.b = l09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l09 l09Var = this.b;
        switch (b) {
            case 0:
                if (!l09Var.T && !l09Var.S) {
                    l09Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!l09Var.T && !l09Var.S) {
                    fl0.d(l09Var.F, l09Var.h);
                    l09Var.G.d();
                    pwc pwcVar = l09Var.r;
                    h09 h09Var = new h09(l09Var, (byte) 0);
                    jwc jwcVar = pwcVar.E;
                    if (jwcVar != null) {
                        if (jwcVar.b != null) {
                            h09Var.run();
                            return;
                        } else {
                            jwcVar.d = h09Var;
                            return;
                        }
                    }
                    h09Var.run();
                    return;
                }
                return;
        }
    }
}
