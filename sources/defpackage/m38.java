package defpackage;
public final class m38 implements Runnable {
    public final byte a;
    public final fm2 b;

    public m38(fm2 fm2Var, byte b) {
        this.a = b;
        this.b = fm2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fm2 fm2Var = this.b;
        switch (b) {
            case 0:
                fm2Var.E(1.0f);
                return;
            default:
                fm2Var.E(1.0f);
                return;
        }
    }
}
