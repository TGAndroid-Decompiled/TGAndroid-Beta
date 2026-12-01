package defpackage;
public final class ct6 implements Runnable {
    public final byte a;
    public final nv6 b;
    public final boolean c;
    public final int d;

    public ct6(nv6 nv6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = nv6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        nv6 nv6Var = this.b;
        switch (b) {
            case 0:
                nv6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                nv6Var.x0[z ? 1 : 0] = false;
                nv6Var.y0[z ? 1 : 0] = true;
                nv6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}
