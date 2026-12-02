package defpackage;
public final class sq1 implements lo8 {
    public boolean a = true;
    public final r99 b;

    public sq1(r99 r99Var) {
        this.b = r99Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        r99 r99Var = this.b;
        if (i == 0 && !this.a) {
            r99Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            r99Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
