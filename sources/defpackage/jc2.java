package defpackage;
public final class jc2 implements Runnable {
    public final byte a;
    public final lc2 b;

    public jc2(lc2 lc2Var, byte b) {
        this.a = b;
        this.b = lc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lc2 lc2Var = this.b;
        switch (b) {
            case 0:
                lc2Var.y.d.Q = false;
                return;
            default:
                lc2Var.y.d.Q = false;
                return;
        }
    }
}
