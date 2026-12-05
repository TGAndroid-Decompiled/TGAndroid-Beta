package defpackage;
public final class hu6 implements Runnable {
    public final byte a;
    public final sw6 b;
    public final boolean c;
    public final int d;

    public hu6(sw6 sw6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = sw6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        sw6 sw6Var = this.b;
        switch (b) {
            case 0:
                sw6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                sw6Var.x0[z ? 1 : 0] = false;
                sw6Var.y0[z ? 1 : 0] = true;
                sw6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}
