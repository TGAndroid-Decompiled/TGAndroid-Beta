package defpackage;
public final class sq3 implements Runnable {
    public final byte a;
    public final br3 b;

    public sq3(br3 br3Var, byte b) {
        this.a = b;
        this.b = br3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        br3 br3Var = this.b;
        switch (b) {
            case 0:
                br3Var.h = true;
                br3Var.d(null);
                return;
            case 1:
                br3Var.d(null);
                return;
            case 2:
                br3Var.d(null);
                return;
            default:
                br3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
