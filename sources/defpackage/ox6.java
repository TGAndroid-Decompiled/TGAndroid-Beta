package defpackage;
public final class ox6 implements Runnable {
    public final byte a;
    public final zz6 b;
    public final boolean c;
    public final int d;

    public ox6(zz6 zz6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = zz6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        zz6 zz6Var = this.b;
        switch (b) {
            case 0:
                zz6Var.u0[z ? 1 : 0] = i;
                return;
            default:
                zz6Var.A0[z ? 1 : 0] = false;
                zz6Var.B0[z ? 1 : 0] = true;
                zz6Var.u0[z ? 1 : 0] = i;
                return;
        }
    }
}
