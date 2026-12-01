package defpackage;
public final class fq1 implements sn8 {
    public boolean a = true;
    public final w89 b;

    public fq1(w89 w89Var) {
        this.b = w89Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        w89 w89Var = this.b;
        if (i == 0 && !this.a) {
            w89Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            w89Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
