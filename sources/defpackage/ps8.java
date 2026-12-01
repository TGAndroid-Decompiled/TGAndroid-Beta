package defpackage;
public final class ps8 implements fnc {
    public int a = 0;
    public byte b;
    public final rs8 c;

    public ps8(rs8 rs8Var) {
        this.c = rs8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        rs8 rs8Var = this.c;
        ?? r2 = rs8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                rs8Var.n = (byte) 1;
            } else {
                rs8Var.n = (byte) 2;
            }
            rs8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        rs8 rs8Var = this.c;
        rs8Var.y = i;
        rs8Var.x = f;
        rs8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            rs8 rs8Var = this.c;
            rs8Var.n = b;
            rs8Var.b();
        }
    }
}
