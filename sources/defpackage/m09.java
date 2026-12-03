package defpackage;
public final class m09 implements Runnable {
    public final byte a;
    public final p09 b;
    public final int c;

    public m09(p09 p09Var, int i, byte b) {
        this.a = b;
        this.b = p09Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        p09 p09Var = this.b;
        switch (b) {
            case 0:
                p09Var.b.e(i, p09Var.d.i(i));
                return;
            default:
                p09Var.b.e(i, p09Var.d.i(i));
                return;
        }
    }
}
