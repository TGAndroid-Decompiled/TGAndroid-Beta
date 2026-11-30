package defpackage;
public final class f05 implements cmc {
    public int a;
    public final p04 b;
    public final n05 c;

    public f05(n05 n05Var, p04 p04Var) {
        this.c = n05Var;
        this.b = p04Var;
        this.a = p04Var.getScrollX();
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
