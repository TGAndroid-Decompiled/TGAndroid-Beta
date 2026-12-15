package defpackage;
public final class sw8 implements lsc {
    public int a = 0;
    public byte b;
    public final uw8 c;

    public sw8(uw8 uw8Var) {
        this.c = uw8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        uw8 uw8Var = this.c;
        ?? r2 = uw8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                uw8Var.n = (byte) 1;
            } else {
                uw8Var.n = (byte) 2;
            }
            uw8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        uw8 uw8Var = this.c;
        uw8Var.y = i;
        uw8Var.x = f;
        uw8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            uw8 uw8Var = this.c;
            uw8Var.n = b;
            uw8Var.b();
        }
    }
}
