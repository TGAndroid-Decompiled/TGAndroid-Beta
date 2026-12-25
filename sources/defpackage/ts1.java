package defpackage;
public final class ts1 implements hz8 {
    public boolean a = true;
    public final bl9 b;

    public ts1(bl9 bl9Var) {
        this.b = bl9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        bl9 bl9Var = this.b;
        if (i == 0 && !this.a) {
            bl9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            bl9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
