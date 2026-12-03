package defpackage;
public final class tq1 implements lo8 {
    public boolean a = true;
    public final s99 b;

    public tq1(s99 s99Var) {
        this.b = s99Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        s99 s99Var = this.b;
        if (i == 0 && !this.a) {
            s99Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            s99Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
