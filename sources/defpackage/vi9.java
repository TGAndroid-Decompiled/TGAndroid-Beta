package defpackage;
public final class vi9 implements zr7 {
    public final int a;
    public final s2b b;
    public final oi9 c;
    public ti9 d;
    public boolean e;

    public vi9(int i, long j) {
        this.a = i;
        s2b s2bVar = new s2b(i, 0L, false);
        this.b = s2bVar;
        s2bVar.p = j;
        oi9 oi9Var = new oi9(i, j, new km7(this, (byte) 28));
        oi9Var.y = true;
        this.c = oi9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        ds7.f(this.a).b(this, ds7.H3);
        this.b.a();
        this.c.o(false);
        this.e = true;
    }

    public final void b() {
        if (!this.e) {
            return;
        }
        ds7.f(this.a).n(this, ds7.H3);
        this.b.f();
        this.c.i();
        this.e = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ti9 ti9Var;
        if (i == ds7.H3 && objArr[1] == this.b && (ti9Var = this.d) != null) {
            ti9Var.run();
        }
    }
}
