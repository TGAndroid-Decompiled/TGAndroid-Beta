package defpackage;
public final class c35 implements crf {
    public int a;
    public final w14 b;
    public final j35 c;

    public c35(j35 j35Var, w14 w14Var) {
        this.c = j35Var;
        this.b = w14Var;
        this.a = w14Var.getScrollX();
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
