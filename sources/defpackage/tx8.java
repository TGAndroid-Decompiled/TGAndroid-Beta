package defpackage;
public final class tx8 implements Runnable {
    public final byte a;
    public final vx8 b;
    public final int c;

    public tx8(vx8 vx8Var, int i, byte b) {
        this.a = b;
        this.b = vx8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vx8 vx8Var = this.b;
        switch (b) {
            case 0:
                vx8Var.b.e(i, vx8Var.d.i(i));
                return;
            default:
                vx8Var.b.e(i, vx8Var.d.i(i));
                return;
        }
    }
}
