package defpackage;
public final class er1 implements sr8 {
    public boolean a = true;
    public final vc9 b;

    public er1(vc9 vc9Var) {
        this.b = vc9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        vc9 vc9Var = this.b;
        if (i == 0 && !this.a) {
            vc9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            vc9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
