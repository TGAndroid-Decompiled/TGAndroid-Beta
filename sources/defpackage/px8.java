package defpackage;
public final class px8 implements Runnable {
    public final byte a;
    public final xx8 b;

    public px8(xx8 xx8Var, boolean z) {
        this.a = (byte) 0;
        this.b = xx8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xx8 xx8Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new px8(xx8Var, (byte) 3));
                bf2 bf2Var = xx8Var.P;
                if (bf2Var != null) {
                    bf2Var.setVisibility(0);
                    bf2 bf2Var2 = xx8Var.P;
                    bf2Var2.j6 = null;
                    bf2Var2.invalidate();
                }
                sv1 sv1Var = xx8Var.i0;
                if (sv1Var != null) {
                    cm.f3(sv1Var);
                    xx8Var.i0 = null;
                    return;
                }
                return;
            case 1:
                xx8Var.b(false);
                return;
            case 2:
                xx8Var.b(false);
                return;
            default:
                xx8Var.c();
                return;
        }
    }

    public px8(xx8 xx8Var, byte b) {
        this.a = b;
        this.b = xx8Var;
    }
}
