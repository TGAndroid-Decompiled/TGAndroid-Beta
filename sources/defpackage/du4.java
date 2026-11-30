package defpackage;
public final class du4 implements Runnable {
    public final byte a;
    public final eu4 b;

    public du4(eu4 eu4Var, byte b) {
        this.a = b;
        this.b = eu4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eu4 eu4Var = this.b;
        switch (b) {
            case 0:
                if (eu4Var.d.K == eu4Var) {
                    eu4Var.d.a0 = false;
                    eu4Var.d.b0 = null;
                    eu4Var.d.h();
                    return;
                }
                return;
            default:
                if (eu4Var.d.K == eu4Var && !eu4Var.b) {
                    eu4Var.d.a0 = true;
                    Runnable runnable = eu4Var.d.b0;
                    eu4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
