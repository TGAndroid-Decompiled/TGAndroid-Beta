package defpackage;
public final class q45 implements wvc {
    public int a;
    public final d34 b;
    public final x45 c;

    public q45(x45 x45Var, d34 d34Var) {
        this.c = x45Var;
        this.b = d34Var;
        this.a = d34Var.getScrollX();
    }

    @Override
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override
    public final void c(int i) {
        this.c.g++;
    }

    @Override
    public final void a(int i) {
    }
}
