package defpackage;
public final class fm9 implements nv7 {
    public final int a;
    public final u6b b;
    public final xl9 c;
    public cm9 d;
    public boolean e;

    public fm9(int i, long j) {
        this.a = i;
        u6b u6bVar = new u6b(i, 0L, false);
        this.b = u6bVar;
        u6bVar.p = j;
        xl9 xl9Var = new xl9(i, j, new lb7(this, (byte) 29));
        xl9Var.x = true;
        this.c = xl9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        rv7.f(this.a).b(this, rv7.J3);
        this.b.a();
        this.c.q(false);
        this.e = true;
    }

    public final void b() {
        if (!this.e) {
            return;
        }
        rv7.f(this.a).n(this, rv7.J3);
        this.b.f();
        this.c.i();
        this.e = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cm9 cm9Var;
        if (i == rv7.J3 && objArr[1] == this.b && (cm9Var = this.d) != null) {
            cm9Var.run();
        }
    }
}
