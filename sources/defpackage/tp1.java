package defpackage;
public final class tp1 implements gl8 {
    public boolean a = true;
    public final q69 b;

    public tp1(q69 q69Var) {
        this.b = q69Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        q69 q69Var = this.b;
        if (i == 0 && !this.a) {
            q69Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            q69Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
