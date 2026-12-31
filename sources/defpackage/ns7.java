package defpackage;
public final class ns7 implements Runnable {
    public final byte a;
    public final ws7 b;

    public ns7(ws7 ws7Var, byte b) {
        this.a = b;
        this.b = ws7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ws7 ws7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                ws7Var.c();
                return;
            case 1:
                ws7Var.getClass();
                ws7Var.i = new ns7(ws7Var, (byte) 2);
                return;
            default:
                ws7Var.o();
                return;
        }
    }
}
