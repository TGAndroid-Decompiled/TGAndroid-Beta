package defpackage;
public final class gu8 implements Runnable {
    public final byte a;
    public final ku8 b;

    public gu8(ku8 ku8Var, byte b) {
        this.a = b;
        this.b = ku8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ku8 ku8Var = this.b;
        switch (b) {
            case 0:
                ku8Var.d();
                return;
            default:
                ku8Var.f();
                return;
        }
    }
}
