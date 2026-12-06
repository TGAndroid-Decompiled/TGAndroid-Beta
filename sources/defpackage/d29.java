package defpackage;
public final class d29 implements Runnable {
    public final byte a;
    public final g29 b;
    public final int c;

    public d29(g29 g29Var, int i, byte b) {
        this.a = b;
        this.b = g29Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        g29 g29Var = this.b;
        switch (b) {
            case 0:
                g29Var.b.e(i, g29Var.d.i(i));
                return;
            default:
                g29Var.b.e(i, g29Var.d.i(i));
                return;
        }
    }
}
