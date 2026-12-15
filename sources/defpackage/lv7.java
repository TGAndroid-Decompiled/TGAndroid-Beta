package defpackage;
public final class lv7 implements Runnable {
    public final byte a;
    public final uv7 b;

    public lv7(uv7 uv7Var, byte b) {
        this.a = b;
        this.b = uv7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uv7 uv7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                uv7Var.c();
                return;
            case 1:
                uv7Var.getClass();
                uv7Var.i = new lv7(uv7Var, (byte) 2);
                return;
            default:
                uv7Var.o();
                return;
        }
    }
}
