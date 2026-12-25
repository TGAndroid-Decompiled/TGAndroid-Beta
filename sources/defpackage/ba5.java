package defpackage;
public final class ba5 implements w3d {
    public int a;
    public final d74 b;
    public final ia5 c;

    public ba5(ia5 ia5Var, d74 d74Var) {
        this.c = ia5Var;
        this.b = d74Var;
        this.a = d74Var.getScrollX();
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
