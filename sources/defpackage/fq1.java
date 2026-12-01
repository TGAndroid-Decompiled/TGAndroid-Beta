package defpackage;
public final class fq1 implements vn8 {
    public boolean a = true;
    public final y89 b;

    public fq1(y89 y89Var) {
        this.b = y89Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        y89 y89Var = this.b;
        if (i == 0 && !this.a) {
            y89Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            y89Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
