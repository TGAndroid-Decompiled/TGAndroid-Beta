package defpackage;
public final class a27 implements Runnable {
    public final byte a;
    public final l47 b;
    public final boolean c;
    public final int d;

    public a27(l47 l47Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = l47Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        l47 l47Var = this.b;
        switch (b) {
            case 0:
                l47Var.u0[z ? 1 : 0] = i;
                return;
            default:
                l47Var.A0[z ? 1 : 0] = false;
                l47Var.B0[z ? 1 : 0] = true;
                l47Var.u0[z ? 1 : 0] = i;
                return;
        }
    }
}
