package defpackage;
public final class tw8 implements nsc {
    public int a = 0;
    public byte b;
    public final vw8 c;

    public tw8(vw8 vw8Var) {
        this.c = vw8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        vw8 vw8Var = this.c;
        ?? r2 = vw8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                vw8Var.n = (byte) 1;
            } else {
                vw8Var.n = (byte) 2;
            }
            vw8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        vw8 vw8Var = this.c;
        vw8Var.y = i;
        vw8Var.x = f;
        vw8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            vw8 vw8Var = this.c;
            vw8Var.n = b;
            vw8Var.b();
        }
    }
}
