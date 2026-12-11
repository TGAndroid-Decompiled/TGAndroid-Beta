package defpackage;
public final class br1 implements wq8 {
    public boolean a = true;
    public final ec9 b;

    public br1(ec9 ec9Var) {
        this.b = ec9Var;
    }

    @Override
    public final void a(float f, float f2) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        ec9 ec9Var = this.b;
        if (i == 0 && !this.a) {
            ec9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            ec9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
