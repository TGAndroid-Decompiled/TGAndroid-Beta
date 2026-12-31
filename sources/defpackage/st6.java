package defpackage;
public final class st6 implements Runnable {
    public final byte a;
    public final cw6 b;
    public final boolean c;
    public final int d;

    public st6(cw6 cw6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = cw6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        cw6 cw6Var = this.b;
        switch (b) {
            case 0:
                cw6Var.u0[z ? 1 : 0] = i;
                return;
            default:
                cw6Var.A0[z ? 1 : 0] = false;
                cw6Var.B0[z ? 1 : 0] = true;
                cw6Var.u0[z ? 1 : 0] = i;
                return;
        }
    }
}
