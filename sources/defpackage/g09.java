package defpackage;
public final class g09 implements Runnable {
    public final byte a;
    public final k09 b;

    public g09(k09 k09Var, byte b) {
        this.a = b;
        this.b = k09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k09 k09Var = this.b;
        switch (b) {
            case 0:
                if (!k09Var.T && !k09Var.S) {
                    k09Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!k09Var.T && !k09Var.S) {
                    fl0.d(k09Var.F, k09Var.h);
                    k09Var.G.d();
                    owc owcVar = k09Var.r;
                    g09 g09Var = new g09(k09Var, (byte) 0);
                    iwc iwcVar = owcVar.E;
                    if (iwcVar != null) {
                        if (iwcVar.b != null) {
                            g09Var.run();
                            return;
                        } else {
                            iwcVar.d = g09Var;
                            return;
                        }
                    }
                    g09Var.run();
                    return;
                }
                return;
        }
    }
}
