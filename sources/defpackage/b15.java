package defpackage;
public final class b15 implements cnc {
    public int a;
    public final l14 b;
    public final j15 c;

    public b15(j15 j15Var, l14 l14Var) {
        this.c = j15Var;
        this.b = l14Var;
        this.a = l14Var.getScrollX();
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
