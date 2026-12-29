package defpackage;
public final class gr1 implements kt8 {
    public boolean a = true;
    public final ne9 b;

    public gr1(ne9 ne9Var) {
        this.b = ne9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        ne9 ne9Var = this.b;
        if (i == 0 && !this.a) {
            ne9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            ne9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
