package defpackage;
public final class m96 implements Runnable {
    public final byte a;
    public final p96 b;

    public m96(p96 p96Var, byte b) {
        this.a = b;
        this.b = p96Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p96 p96Var = this.b;
        switch (b) {
            case 0:
                p96Var.b();
                return;
            case 1:
                p96Var.v(new wzf(), false);
                return;
            default:
                p96Var.c();
                return;
        }
    }
}
