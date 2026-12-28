package defpackage;
public final class un7 implements Runnable {
    public final byte a;
    public final wn7 b;

    public un7(wn7 wn7Var, byte b) {
        this.a = b;
        this.b = wn7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wn7 wn7Var = this.b;
        switch (b) {
            case 0:
                wn7Var.A();
                return;
            case 1:
                wn7Var.a();
                return;
            default:
                wn7Var.p(true);
                return;
        }
    }
}
