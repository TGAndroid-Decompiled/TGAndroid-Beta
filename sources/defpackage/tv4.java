package defpackage;
public final class tv4 implements Runnable {
    public final byte a;
    public final uv4 b;

    public tv4(uv4 uv4Var, byte b) {
        this.a = b;
        this.b = uv4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uv4 uv4Var = this.b;
        switch (b) {
            case 0:
                if (uv4Var.d.N == uv4Var) {
                    uv4Var.d.d0 = false;
                    uv4Var.d.e0 = null;
                    uv4Var.d.h();
                    return;
                }
                return;
            default:
                if (uv4Var.d.N == uv4Var && !uv4Var.b) {
                    uv4Var.d.d0 = true;
                    Runnable runnable = uv4Var.d.e0;
                    uv4Var.d.e0 = null;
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
