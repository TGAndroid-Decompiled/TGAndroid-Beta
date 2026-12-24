package defpackage;
public final class k37 implements Runnable {
    public final byte a;
    public final x57 b;
    public final boolean c;
    public final int d;

    public k37(x57 x57Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = x57Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                x57Var.u0[z ? 1 : 0] = i;
                return;
            default:
                x57Var.A0[z ? 1 : 0] = false;
                x57Var.B0[z ? 1 : 0] = true;
                x57Var.u0[z ? 1 : 0] = i;
                return;
        }
    }
}
