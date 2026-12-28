package defpackage;
public final class cp0 implements Runnable {
    public final byte a;
    public final rp0 b;

    public cp0(rp0 rp0Var, byte b) {
        this.a = b;
        this.b = rp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rp0 rp0Var = this.b;
        switch (b) {
            case 0:
                rp0Var.a(null);
                return;
            default:
                nm.h3(new cp0(rp0Var, (byte) 0));
                return;
        }
    }
}
