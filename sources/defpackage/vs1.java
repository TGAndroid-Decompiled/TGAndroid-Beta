package defpackage;
public final class vs1 implements g09 {
    public boolean a = true;
    public final bm9 b;

    public vs1(bm9 bm9Var) {
        this.b = bm9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        bm9 bm9Var = this.b;
        if (i == 0 && !this.a) {
            bm9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            bm9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
