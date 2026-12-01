package defpackage;
public final class op1 implements Runnable {
    public final byte a = 1;
    public final byte b;
    public final ov1 c;
    public final boolean d;

    public op1(int i, ov1 ov1Var, boolean z) {
        this.b = i;
        this.c = ov1Var;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        ov1 ov1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                ov1Var.fd(b2, z);
                return;
            default:
                if (b2 != 2) {
                    ov1Var.ja();
                    ov1Var.Cc();
                }
                jq2.f(p31.b0(ov1Var), b2, z);
                return;
        }
    }

    public op1(ov1 ov1Var, boolean z, int i) {
        this.c = ov1Var;
        this.d = z;
        this.b = i;
    }
}
