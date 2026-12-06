package defpackage;
public final class nu6 implements Runnable {
    public final byte a;
    public final yw6 b;
    public final boolean c;
    public final int d;

    public nu6(yw6 yw6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = yw6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        yw6 yw6Var = this.b;
        switch (b) {
            case 0:
                yw6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                yw6Var.x0[z ? 1 : 0] = false;
                yw6Var.y0[z ? 1 : 0] = true;
                yw6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}
