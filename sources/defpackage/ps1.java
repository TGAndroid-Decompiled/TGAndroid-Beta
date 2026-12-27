package defpackage;
public final class ps1 implements c09 {
    public boolean a = true;
    public final vl9 b;

    public ps1(vl9 vl9Var) {
        this.b = vl9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        vl9 vl9Var = this.b;
        if (i == 0 && !this.a) {
            vl9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            vl9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
