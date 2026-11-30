package defpackage;
public final class dz8 implements Runnable {
    public final byte a;
    public final hz8 b;

    public dz8(hz8 hz8Var, byte b) {
        this.a = b;
        this.b = hz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hz8 hz8Var = this.b;
        switch (b) {
            case 0:
                if (!hz8Var.T && !hz8Var.S) {
                    hz8Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!hz8Var.T && !hz8Var.S) {
                    uk0.c(hz8Var.F, hz8Var.h);
                    hz8Var.G.d();
                    lvc lvcVar = hz8Var.r;
                    dz8 dz8Var = new dz8(hz8Var, (byte) 0);
                    fvc fvcVar = lvcVar.E;
                    if (fvcVar != null) {
                        if (fvcVar.b != null) {
                            dz8Var.run();
                            return;
                        } else {
                            fvcVar.d = dz8Var;
                            return;
                        }
                    }
                    dz8Var.run();
                    return;
                }
                return;
        }
    }
}
