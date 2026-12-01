package defpackage;
public final class ms8 implements cnc {
    public int a = 0;
    public byte b;
    public final os8 c;

    public ms8(os8 os8Var) {
        this.c = os8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        os8 os8Var = this.c;
        ?? r2 = os8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                os8Var.n = (byte) 1;
            } else {
                os8Var.n = (byte) 2;
            }
            os8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        os8 os8Var = this.c;
        os8Var.y = i;
        os8Var.x = f;
        os8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            os8 os8Var = this.c;
            os8Var.n = b;
            os8Var.b();
        }
    }
}
