package defpackage;
public final class pw8 implements dsc {
    public int a = 0;
    public byte b;
    public final rw8 c;

    public pw8(rw8 rw8Var) {
        this.c = rw8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        rw8 rw8Var = this.c;
        ?? r2 = rw8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                rw8Var.n = (byte) 1;
            } else {
                rw8Var.n = (byte) 2;
            }
            rw8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        rw8 rw8Var = this.c;
        rw8Var.y = i;
        rw8Var.x = f;
        rw8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            rw8 rw8Var = this.c;
            rw8Var.n = b;
            rw8Var.b();
        }
    }
}
