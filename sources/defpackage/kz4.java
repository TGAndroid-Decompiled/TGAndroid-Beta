package defpackage;
public final class kz4 implements ukc {
    public int a;
    public final m04 b;
    public final sz4 c;

    public kz4(sz4 sz4Var, m04 m04Var) {
        this.c = sz4Var;
        this.b = m04Var;
        this.a = m04Var.getScrollX();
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
