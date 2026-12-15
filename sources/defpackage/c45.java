package defpackage;
public final class c45 implements dsc {
    public int a;
    public final b34 b;
    public final j45 c;

    public c45(j45 j45Var, b34 b34Var) {
        this.c = j45Var;
        this.b = b34Var;
        this.a = b34Var.getScrollX();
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
