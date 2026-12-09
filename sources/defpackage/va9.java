package defpackage;
public final class va9 implements Runnable {
    public final byte a;
    public final rp0 b;
    public final la9 c;

    public va9(rp0 rp0Var, la9 la9Var, byte b) {
        this.a = b;
        this.b = rp0Var;
        this.c = la9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        la9 la9Var = this.c;
        rp0 rp0Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new va9(rp0Var, la9Var, (byte) 1));
                return;
            default:
                rp0Var.removeView(la9Var);
                return;
        }
    }
}
