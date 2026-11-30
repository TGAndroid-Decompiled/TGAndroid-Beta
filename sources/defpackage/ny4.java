package defpackage;
public final class ny4 implements Runnable {
    public final byte a;
    public final py4 b;
    public final boolean c;

    public ny4(py4 py4Var, boolean z, byte b) {
        this.a = b;
        this.b = py4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        py4 py4Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    py4Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    py4Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
