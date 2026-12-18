package defpackage;
public final class o39 implements x2d {
    public int a = 0;
    public byte b;
    public final q39 c;

    public o39(q39 q39Var) {
        this.c = q39Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        q39 q39Var = this.c;
        ?? r2 = q39Var.H;
        if (i2 == 0) {
            if (i <= r2) {
                q39Var.n = (byte) 1;
            } else {
                q39Var.n = (byte) 2;
            }
            q39Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        q39 q39Var = this.c;
        q39Var.y = i;
        q39Var.x = f;
        q39Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            q39 q39Var = this.c;
            q39Var.n = b;
            q39Var.b();
        }
    }
}
