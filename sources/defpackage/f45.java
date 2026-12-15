package defpackage;
public final class f45 implements nsc {
    public int a;
    public final e34 b;
    public final m45 c;

    public f45(m45 m45Var, e34 e34Var) {
        this.c = m45Var;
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
