package defpackage;
public final class fs6 implements Runnable {
    public final byte a;
    public final qu6 b;
    public final boolean c;
    public final int d;

    public fs6(qu6 qu6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = qu6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        qu6 qu6Var = this.b;
        switch (b) {
            case 0:
                qu6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                qu6Var.x0[z ? 1 : 0] = false;
                qu6Var.y0[z ? 1 : 0] = true;
                qu6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}
