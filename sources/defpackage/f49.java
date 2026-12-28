package defpackage;
public final class f49 implements Runnable {
    public final byte a;
    public final j49 b;

    public f49(j49 j49Var, byte b) {
        this.a = b;
        this.b = j49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j49 j49Var = this.b;
        switch (b) {
            case 0:
                if (!j49Var.W && !j49Var.V) {
                    j49Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!j49Var.W && !j49Var.V) {
                    vm0.d(j49Var.I, j49Var.h);
                    j49Var.J.d();
                    oof oofVar = j49Var.r;
                    f49 f49Var = new f49(j49Var, (byte) 0);
                    iof iofVar = oofVar.H;
                    if (iofVar != null) {
                        if (iofVar.b != null) {
                            f49Var.run();
                            return;
                        } else {
                            iofVar.d = f49Var;
                            return;
                        }
                    }
                    f49Var.run();
                    return;
                }
                return;
        }
    }
}
