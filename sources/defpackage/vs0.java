package defpackage;
public final class vs0 implements Runnable {
    public final byte a;
    public final zs0 b;

    public vs0(zs0 zs0Var, byte b) {
        this.a = b;
        this.b = zs0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zs0 zs0Var = this.b;
        switch (b) {
            case 0:
                zs0Var.s0();
                return;
            default:
                zs0Var.getSendMessagesHelper().q0(fba.d("/start", zs0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
        }
    }
}
