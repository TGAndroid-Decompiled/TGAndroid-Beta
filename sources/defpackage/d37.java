package defpackage;
public final class d37 implements Runnable {
    public final byte a;
    public final q57 b;
    public final boolean c;
    public final int d;

    public d37(q57 q57Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = q57Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        q57 q57Var = this.b;
        switch (b) {
            case 0:
                q57Var.u0[z ? 1 : 0] = i;
                return;
            default:
                q57Var.A0[z ? 1 : 0] = false;
                q57Var.B0[z ? 1 : 0] = true;
                q57Var.u0[z ? 1 : 0] = i;
                return;
        }
    }
}
