package defpackage;
public final class iv9 implements Runnable {
    public final byte a;
    public final lv9 b;

    public iv9(lv9 lv9Var, byte b) {
        this.a = b;
        this.b = lv9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lv9 lv9Var = this.b;
        switch (b) {
            case 0:
                if (lv9Var.W != 0) {
                    lv9Var.V = true;
                    return;
                }
                return;
            default:
                lv9Var.c();
                return;
        }
    }
}
