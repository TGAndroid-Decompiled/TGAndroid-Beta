package defpackage;
public final class l25 implements aqc {
    public int a;
    public final l24 b;
    public final t25 c;

    public l25(t25 t25Var, l24 l24Var) {
        this.c = t25Var;
        this.b = l24Var;
        this.a = l24Var.getScrollX();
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
