package defpackage;
public final class e45 implements lsc {
    public int a;
    public final d34 b;
    public final l45 c;

    public e45(l45 l45Var, d34 d34Var) {
        this.c = l45Var;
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
