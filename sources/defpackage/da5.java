package defpackage;
public final class da5 implements h5d {
    public int a;
    public final f74 b;
    public final ka5 c;

    public da5(ka5 ka5Var, f74 f74Var) {
        this.c = ka5Var;
        this.b = f74Var;
        this.a = f74Var.getScrollX();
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
