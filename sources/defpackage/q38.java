package defpackage;
public final class q38 implements Runnable {
    public final byte a;
    public final u38 b;

    public q38(u38 u38Var, byte b) {
        this.a = b;
        this.b = u38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u38 u38Var = this.b;
        switch (b) {
            case 0:
                u38Var.c = null;
                vp8 vp8Var = u38Var.a;
                if (vp8Var != null) {
                    vp8Var.c0();
                    return;
                }
                return;
            default:
                u38Var.b();
                return;
        }
    }
}
