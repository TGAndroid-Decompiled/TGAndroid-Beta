package defpackage;
public final class gs8 implements Runnable {
    public final byte a;
    public final js8 b;

    public gs8(js8 js8Var, byte b) {
        this.a = b;
        this.b = js8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        js8 js8Var = this.b;
        switch (b) {
            case 0:
                js8Var.a(true);
                return;
            default:
                js8Var.d();
                return;
        }
    }
}
