package defpackage;
public final class vh8 implements Runnable {
    public final byte a;
    public final zh8 b;

    public vh8(zh8 zh8Var, byte b) {
        this.a = b;
        this.b = zh8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zh8 zh8Var = this.b;
        switch (b) {
            case 0:
                zh8Var.d();
                return;
            default:
                zh8Var.f();
                return;
        }
    }
}
