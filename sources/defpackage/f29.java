package defpackage;
public final class f29 implements Runnable {
    public final byte a;
    public final j29 b;

    public f29(j29 j29Var, byte b) {
        this.a = b;
        this.b = j29Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j29 j29Var = this.b;
        switch (b) {
            case 0:
                if (!j29Var.T && !j29Var.S) {
                    j29Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!j29Var.T && !j29Var.S) {
                    sl0.d(j29Var.F, j29Var.h);
                    j29Var.G.d();
                    czc czcVar = j29Var.r;
                    f29 f29Var = new f29(j29Var, (byte) 0);
                    wyc wycVar = czcVar.E;
                    if (wycVar != null) {
                        if (wycVar.b != null) {
                            f29Var.run();
                            return;
                        } else {
                            wycVar.d = f29Var;
                            return;
                        }
                    }
                    f29Var.run();
                    return;
                }
                return;
        }
    }
}
