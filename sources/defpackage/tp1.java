package defpackage;
public final class tp1 implements qm8 {
    public boolean a = true;
    public final w79 b;

    public tp1(w79 w79Var) {
        this.b = w79Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        w79 w79Var = this.b;
        if (i == 0 && !this.a) {
            w79Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            w79Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
