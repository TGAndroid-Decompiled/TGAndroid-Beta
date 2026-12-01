package defpackage;
public final class c15 implements fnc {
    public int a;
    public final m14 b;
    public final k15 c;

    public c15(k15 k15Var, m14 m14Var) {
        this.c = k15Var;
        this.b = m14Var;
        this.a = m14Var.getScrollX();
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
