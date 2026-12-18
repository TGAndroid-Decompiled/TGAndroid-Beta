package defpackage;
public final class ri7 implements Runnable {
    public final byte a;
    public final si7 b;

    public ri7(si7 si7Var, byte b) {
        this.a = b;
        this.b = si7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        si7 si7Var = this.b;
        switch (b) {
            case 0:
                si7Var.W = null;
                if (g31.a) {
                    pj4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                si7Var.W = null;
                if (g31.a) {
                    pj4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
