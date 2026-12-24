package defpackage;
public final class ky8 implements wvc {
    public int a = 0;
    public byte b;
    public final my8 c;

    public ky8(my8 my8Var) {
        this.c = my8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        my8 my8Var = this.c;
        ?? r2 = my8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                my8Var.n = (byte) 1;
            } else {
                my8Var.n = (byte) 2;
            }
            my8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        my8 my8Var = this.c;
        my8Var.y = i;
        my8Var.x = f;
        my8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            my8 my8Var = this.c;
            my8Var.n = b;
            my8Var.b();
        }
    }
}
