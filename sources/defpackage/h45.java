package defpackage;
public final class h45 implements psc {
    public int a;
    public final e34 b;
    public final o45 c;

    public h45(o45 o45Var, e34 e34Var) {
        this.c = o45Var;
        this.b = e34Var;
        this.a = e34Var.getScrollX();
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
