package defpackage;
public final class i31 implements Runnable {
    public final byte a;
    public final o21 b;

    public i31(o21 o21Var, byte b) {
        this.a = b;
        this.b = o21Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o21 o21Var = this.b;
        switch (b) {
            case 0:
                o21Var.performHapticFeedback(3, 2);
                return;
            default:
                o21Var.performHapticFeedback(3, 2);
                return;
        }
    }
}
