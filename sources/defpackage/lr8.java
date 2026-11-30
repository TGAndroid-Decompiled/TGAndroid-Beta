package defpackage;
public final class lr8 implements cmc {
    public int a = 0;
    public byte b;
    public final nr8 c;

    public lr8(nr8 nr8Var) {
        this.c = nr8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        nr8 nr8Var = this.c;
        ?? r2 = nr8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                nr8Var.n = (byte) 1;
            } else {
                nr8Var.n = (byte) 2;
            }
            nr8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        nr8 nr8Var = this.c;
        nr8Var.y = i;
        nr8Var.x = f;
        nr8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            nr8 nr8Var = this.c;
            nr8Var.n = b;
            nr8Var.b();
        }
    }
}
