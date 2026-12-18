package defpackage;
public final class u85 implements x2d {
    public int a;
    public final y54 b;
    public final b95 c;

    public u85(b95 b95Var, y54 y54Var) {
        this.c = b95Var;
        this.b = y54Var;
        this.a = y54Var.getScrollX();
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
