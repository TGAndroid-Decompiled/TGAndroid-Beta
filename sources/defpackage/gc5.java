package defpackage;
public final class gc5 implements Runnable {
    public final byte a;
    public final kc5 b;

    public gc5(kc5 kc5Var, byte b) {
        this.a = b;
        this.b = kc5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kc5 kc5Var = this.b;
        switch (b) {
            case 0:
                lc5.d(kc5Var);
                return;
            default:
                lc5.d(kc5Var);
                return;
        }
    }
}
