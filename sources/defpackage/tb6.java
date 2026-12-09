package defpackage;
public final class tb6 implements Runnable {
    public final byte a;
    public final xb6 b;

    public tb6(xb6 xb6Var, byte b) {
        this.a = b;
        this.b = xb6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xb6 xb6Var = this.b;
        switch (b) {
            case 0:
                xb6Var.b();
                return;
            default:
                xb6Var.c();
                return;
        }
    }
}
