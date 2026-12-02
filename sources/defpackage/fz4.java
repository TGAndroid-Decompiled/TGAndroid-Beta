package defpackage;
public final class fz4 implements su3 {
    public final byte a;
    public final iz4 b;

    public fz4(iz4 iz4Var, byte b) {
        this.a = b;
        this.b = iz4Var;
    }

    @Override
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        iz4 iz4Var = this.b;
        switch (b) {
            case 0:
                iz4Var.b(f / 1000.0f);
                return;
            default:
                iz4Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
