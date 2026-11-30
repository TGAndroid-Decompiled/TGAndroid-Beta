package defpackage;
public final class dq8 implements ukc {
    public int a = 0;
    public byte b;
    public final fq8 c;

    public dq8(fq8 fq8Var) {
        this.c = fq8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        fq8 fq8Var = this.c;
        ?? r2 = fq8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                fq8Var.n = (byte) 1;
            } else {
                fq8Var.n = (byte) 2;
            }
            fq8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        fq8 fq8Var = this.c;
        fq8Var.y = i;
        fq8Var.x = f;
        fq8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            fq8 fq8Var = this.c;
            fq8Var.n = b;
            fq8Var.b();
        }
    }
}
