package defpackage;
public final class d96 implements Runnable {
    public final byte a;
    public final i96 b;

    public d96(i96 i96Var, byte b) {
        this.a = b;
        this.b = i96Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                i96Var.b();
                return;
            default:
                i96Var.c();
                return;
        }
    }
}
