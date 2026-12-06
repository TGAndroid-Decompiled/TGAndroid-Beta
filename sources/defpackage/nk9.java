package defpackage;
public final class nk9 implements ut7 {
    public final int a;
    public final o4b b;
    public final gk9 c;
    public lk9 d;
    public boolean e;

    public nk9(int i, long j) {
        this.a = i;
        o4b o4bVar = new o4b(i, 0L, false);
        this.b = o4bVar;
        o4bVar.p = j;
        gk9 gk9Var = new gk9(i, j, new cn7(this, (byte) 27));
        gk9Var.y = true;
        this.c = gk9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        yt7.f(this.a).b(this, yt7.J3);
        this.b.a();
        this.c.o(false);
        this.e = true;
    }

    public final void b() {
        if (!this.e) {
            return;
        }
        yt7.f(this.a).n(this, yt7.J3);
        this.b.f();
        this.c.i();
        this.e = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lk9 lk9Var;
        if (i == yt7.J3 && objArr[1] == this.b && (lk9Var = this.d) != null) {
            lk9Var.run();
        }
    }
}
