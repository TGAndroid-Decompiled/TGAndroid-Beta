package defpackage;
public final class id1 implements Runnable {
    public final byte a;
    public final jd1 b;
    public final boolean c;

    public id1(jd1 jd1Var, boolean z, byte b) {
        this.a = b;
        this.b = jd1Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        jd1 jd1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    jd1Var.Y0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    jd1Var.c1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
