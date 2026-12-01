package defpackage;
public final class fq1 implements wn8 {
    public boolean a = true;
    public final a99 b;

    public fq1(a99 a99Var) {
        this.b = a99Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        a99 a99Var = this.b;
        if (i == 0 && !this.a) {
            a99Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            a99Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
