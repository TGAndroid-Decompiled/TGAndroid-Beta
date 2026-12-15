package defpackage;
public final class es8 implements Runnable {
    public final byte a;
    public final hs8 b;

    public es8(hs8 hs8Var, byte b) {
        this.a = b;
        this.b = hs8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hs8 hs8Var = this.b;
        switch (b) {
            case 0:
                hs8Var.a(true);
                return;
            default:
                hs8Var.d();
                return;
        }
    }
}
