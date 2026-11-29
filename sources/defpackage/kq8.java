package defpackage;
public final class kq8 implements flc {
    public int a = 0;
    public byte b;
    public final mq8 c;

    public kq8(mq8 mq8Var) {
        this.c = mq8Var;
    }

    @Override
    public final void a(int i) {
        int i2 = this.a;
        mq8 mq8Var = this.c;
        ?? r2 = mq8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                mq8Var.n = (byte) 1;
            } else {
                mq8Var.n = (byte) 2;
            }
            mq8Var.b();
        } else if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        mq8 mq8Var = this.c;
        mq8Var.y = i;
        mq8Var.x = f;
        mq8Var.d();
    }

    @Override
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            mq8 mq8Var = this.c;
            mq8Var.n = b;
            mq8Var.b();
        }
    }
}
