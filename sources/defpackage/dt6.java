package defpackage;
public final class dt6 implements Runnable {
    public final byte a;
    public final ov6 b;
    public final boolean c;
    public final int d;

    public dt6(ov6 ov6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = ov6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        ov6 ov6Var = this.b;
        switch (b) {
            case 0:
                ov6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                ov6Var.x0[z ? 1 : 0] = false;
                ov6Var.y0[z ? 1 : 0] = true;
                ov6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}
