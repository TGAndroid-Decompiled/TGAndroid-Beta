package defpackage;
public final class di9 implements gr7 {
    public final int a;
    public final w1b b;
    public final wh9 c;
    public bi9 d;
    public boolean e;

    public di9(int i, long j) {
        this.a = i;
        w1b w1bVar = new w1b(i, 0L, false);
        this.b = w1bVar;
        w1bVar.p = j;
        wh9 wh9Var = new wh9(i, j, new ul7(this, (byte) 28));
        wh9Var.y = true;
        this.c = wh9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        kr7.f(this.a).b(this, kr7.H3);
        this.b.a();
        this.c.o(false);
        this.e = true;
    }

    public final void b() {
        if (!this.e) {
            return;
        }
        kr7.f(this.a).n(this, kr7.H3);
        this.b.f();
        this.c.i();
        this.e = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bi9 bi9Var;
        if (i == kr7.H3 && objArr[1] == this.b && (bi9Var = this.d) != null) {
            bi9Var.run();
        }
    }
}
