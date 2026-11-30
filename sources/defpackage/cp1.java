package defpackage;
public final class cp1 implements Runnable {
    public final byte a = 1;
    public final byte b;
    public final cv1 c;
    public final boolean d;

    public cp1(int i, cv1 cv1Var, boolean z) {
        this.b = i;
        this.c = cv1Var;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        cv1 cv1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                cv1Var.fd(b2, z);
                return;
            default:
                if (b2 != 2) {
                    cv1Var.ja();
                    cv1Var.Cc();
                }
                pp2.f(e31.b0(cv1Var), b2, z);
                return;
        }
    }

    public cp1(cv1 cv1Var, boolean z, int i) {
        this.c = cv1Var;
        this.d = z;
        this.b = i;
    }
}
