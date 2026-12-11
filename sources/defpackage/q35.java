package defpackage;
public final class q35 implements kqc {
    public int a;
    public final n24 b;
    public final y35 c;

    public q35(y35 y35Var, n24 n24Var) {
        this.c = y35Var;
        this.b = n24Var;
        this.a = n24Var.getScrollX();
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
