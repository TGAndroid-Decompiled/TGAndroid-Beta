package defpackage;
public final class dr1 implements gr8 {
    public boolean a = true;
    public final nc9 b;

    public dr1(nc9 nc9Var) {
        this.b = nc9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        nc9 nc9Var = this.b;
        if (i == 0 && !this.a) {
            nc9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            nc9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
