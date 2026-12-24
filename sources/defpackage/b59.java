package defpackage;
public final class b59 implements h5d {
    public int a = 0;
    public byte b;
    public final d59 c;

    public b59(d59 d59Var) {
        this.c = d59Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        d59 d59Var = this.c;
        ?? r2 = d59Var.H;
        if (i2 == 0) {
            if (i <= r2) {
                d59Var.n = (byte) 1;
            } else {
                d59Var.n = (byte) 2;
            }
            d59Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        d59 d59Var = this.c;
        d59Var.y = i;
        d59Var.x = f;
        d59Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            d59 d59Var = this.c;
            d59Var.n = b;
            d59Var.b();
        }
    }
}
