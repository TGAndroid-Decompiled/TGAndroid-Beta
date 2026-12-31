package defpackage;
public final class nq1 implements mo8 {
    public boolean a = true;
    public final c99 b;

    public nq1(c99 c99Var) {
        this.b = c99Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        c99 c99Var = this.b;
        if (i == 0 && !this.a) {
            c99Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            c99Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
