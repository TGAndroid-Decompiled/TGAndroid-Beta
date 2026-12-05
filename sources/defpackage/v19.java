package defpackage;
public final class v19 implements Runnable {
    public final byte a;
    public final x19 b;
    public final int c;

    public v19(x19 x19Var, int i, byte b) {
        this.a = b;
        this.b = x19Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        x19 x19Var = this.b;
        switch (b) {
            case 0:
                x19Var.b.e(i, x19Var.d.i(i));
                return;
            default:
                x19Var.b.e(i, x19Var.d.i(i));
                return;
        }
    }
}
