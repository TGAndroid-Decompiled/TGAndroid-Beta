package defpackage;
public final class ky4 implements yt3 {
    public final byte a;
    public final ny4 b;

    public ky4(ny4 ny4Var, byte b) {
        this.a = b;
        this.b = ny4Var;
    }

    @Override
    public final void a(qua quaVar, float f, float f2) {
        byte b = this.a;
        ny4 ny4Var = this.b;
        switch (b) {
            case 0:
                ny4Var.b(f / 1000.0f);
                return;
            default:
                ny4Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
