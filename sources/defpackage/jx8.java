package defpackage;
public final class jx8 implements Runnable {
    public final byte a;
    public final mx8 b;
    public final int c;

    public jx8(mx8 mx8Var, int i, byte b) {
        this.a = b;
        this.b = mx8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mx8 mx8Var = this.b;
        switch (b) {
            case 0:
                mx8Var.b.e(i, mx8Var.d.i(i));
                return;
            default:
                mx8Var.b.e(i, mx8Var.d.i(i));
                return;
        }
    }
}
