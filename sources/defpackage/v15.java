package defpackage;
public final class v15 implements doc {
    public int a;
    public final g24 b;
    public final d25 c;

    public v15(d25 d25Var, g24 g24Var) {
        this.c = d25Var;
        this.b = g24Var;
        this.a = g24Var.getScrollX();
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
