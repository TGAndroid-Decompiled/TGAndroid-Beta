package defpackage;
public final class c41 implements Runnable {
    public final byte a;
    public final i31 b;

    public c41(i31 i31Var, byte b) {
        this.a = b;
        this.b = i31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i31 i31Var = this.b;
        switch (b) {
            case 0:
                i31Var.performHapticFeedback(3, 2);
                return;
            default:
                i31Var.performHapticFeedback(3, 2);
                return;
        }
    }
}
