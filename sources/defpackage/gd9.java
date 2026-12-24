package defpackage;
public final class gd9 implements Runnable {
    public final byte a;
    public final kd9 b;

    public gd9(kd9 kd9Var, byte b) {
        this.a = b;
        this.b = kd9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kd9 kd9Var = this.b;
        switch (b) {
            case 0:
                if (!kd9Var.W && !kd9Var.V) {
                    kd9Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!kd9Var.W && !kd9Var.V) {
                    vn0.d(kd9Var.I, kd9Var.h);
                    kd9Var.J.d();
                    ved vedVar = kd9Var.r;
                    gd9 gd9Var = new gd9(kd9Var, (byte) 0);
                    oed oedVar = vedVar.H;
                    if (oedVar != null) {
                        if (oedVar.b != null) {
                            gd9Var.run();
                            return;
                        } else {
                            oedVar.d = gd9Var;
                            return;
                        }
                    }
                    gd9Var.run();
                    return;
                }
                return;
        }
    }
}
