package defpackage;
public final class ou8 implements tpc {
    public int a = 0;
    public byte b;
    public final qu8 c;

    public ou8(qu8 qu8Var) {
        this.c = qu8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        qu8 qu8Var = this.c;
        ?? r2 = qu8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                qu8Var.n = (byte) 1;
            } else {
                qu8Var.n = (byte) 2;
            }
            qu8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        qu8 qu8Var = this.c;
        qu8Var.y = i;
        qu8Var.x = f;
        qu8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            qu8 qu8Var = this.c;
            qu8Var.n = b;
            qu8Var.b();
        }
    }
}
