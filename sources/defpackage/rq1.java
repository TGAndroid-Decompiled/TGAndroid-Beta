package defpackage;
public final class rq1 implements ql8 {
    public boolean a = true;
    public final x69 b;

    public rq1(x69 x69Var) {
        this.b = x69Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        x69 x69Var = this.b;
        if (i == 0 && !this.a) {
            x69Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            x69Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
