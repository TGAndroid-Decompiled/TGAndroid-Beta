package defpackage;
public final class et8 implements doc {
    public int a = 0;
    public byte b;
    public final gt8 c;

    public et8(gt8 gt8Var) {
        this.c = gt8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        gt8 gt8Var = this.c;
        ?? r2 = gt8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                gt8Var.n = (byte) 1;
            } else {
                gt8Var.n = (byte) 2;
            }
            gt8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        gt8 gt8Var = this.c;
        gt8Var.y = i;
        gt8Var.x = f;
        gt8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            gt8 gt8Var = this.c;
            gt8Var.n = b;
            gt8Var.b();
        }
    }
}
