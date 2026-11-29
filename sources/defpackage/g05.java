package defpackage;
public final class g05 implements flc {
    public int a;
    public final i14 b;
    public final o05 c;

    public g05(o05 o05Var, i14 i14Var) {
        this.c = o05Var;
        this.b = i14Var;
        this.a = i14Var.getScrollX();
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
