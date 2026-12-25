package defpackage;
public final class gc9 implements Runnable {
    public final byte a;
    public final kc9 b;

    public gc9(kc9 kc9Var, byte b) {
        this.a = b;
        this.b = kc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kc9 kc9Var = this.b;
        switch (b) {
            case 0:
                if (!kc9Var.W && !kc9Var.V) {
                    kc9Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!kc9Var.W && !kc9Var.V) {
                    un0.d(kc9Var.I, kc9Var.h);
                    kc9Var.J.d();
                    kdd kddVar = kc9Var.r;
                    gc9 gc9Var = new gc9(kc9Var, (byte) 0);
                    edd eddVar = kddVar.H;
                    if (eddVar != null) {
                        if (eddVar.b != null) {
                            gc9Var.run();
                            return;
                        } else {
                            eddVar.d = gc9Var;
                            return;
                        }
                    }
                    gc9Var.run();
                    return;
                }
                return;
        }
    }
}
