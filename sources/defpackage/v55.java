package defpackage;
public final class v55 implements bff {
    public int a;
    public final p34 b;
    public final c65 c;

    public v55(c65 c65Var, p34 p34Var) {
        this.c = c65Var;
        this.b = p34Var;
        this.a = p34Var.getScrollX();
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
