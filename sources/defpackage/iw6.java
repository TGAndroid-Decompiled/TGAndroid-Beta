package defpackage;
public final class iw6 implements Runnable {
    public final byte a;
    public final sy6 b;
    public final boolean c;
    public final int d;

    public iw6(sy6 sy6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = sy6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        sy6 sy6Var = this.b;
        switch (b) {
            case 0:
                sy6Var.u0[z ? 1 : 0] = i;
                return;
            default:
                sy6Var.A0[z ? 1 : 0] = false;
                sy6Var.B0[z ? 1 : 0] = true;
                sy6Var.u0[z ? 1 : 0] = i;
                return;
        }
    }
}
