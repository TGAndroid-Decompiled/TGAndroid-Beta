package defpackage;
public final class uu8 implements aqc {
    public int a = 0;
    public byte b;
    public final wu8 c;

    public uu8(wu8 wu8Var) {
        this.c = wu8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        wu8 wu8Var = this.c;
        ?? r2 = wu8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                wu8Var.n = (byte) 1;
            } else {
                wu8Var.n = (byte) 2;
            }
            wu8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        wu8 wu8Var = this.c;
        wu8Var.y = i;
        wu8Var.x = f;
        wu8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            wu8 wu8Var = this.c;
            wu8Var.n = b;
            wu8Var.b();
        }
    }
}
