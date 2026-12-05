package defpackage;
public final class sq1 implements tp8 {
    public boolean a = true;
    public final za9 b;

    public sq1(za9 za9Var) {
        this.b = za9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        za9 za9Var = this.b;
        if (i == 0 && !this.a) {
            za9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            za9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
