package defpackage;
public final class p28 implements Runnable {
    public final byte a;
    public final u28 b;

    public p28(u28 u28Var, byte b) {
        this.a = b;
        this.b = u28Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u28 u28Var = this.b;
        switch (b) {
            case 0:
                if (u28Var.j2) {
                    u28Var.j2 = false;
                    u28Var.b2.setLoading(false);
                    u28Var.W0();
                    return;
                }
                return;
            case 1:
                if (!u28Var.h2) {
                    u28Var.h2 = true;
                    u28Var.g2 = false;
                    u28Var.f2 = false;
                    u28Var.dismiss();
                    Runnable runnable = u28Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!u28Var.i2) {
                    u28Var.i2 = true;
                    Runnable runnable2 = u28Var.s2;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                u28Var.V0();
                return;
            default:
                u28Var.dismiss();
                return;
        }
    }
}
