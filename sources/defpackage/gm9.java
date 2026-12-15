package defpackage;
public final class gm9 implements ov7 {
    public final int a;
    public final v6b b;
    public final yl9 c;
    public dm9 d;
    public boolean e;

    public gm9(int i, long j) {
        this.a = i;
        v6b v6bVar = new v6b(i, 0L, false);
        this.b = v6bVar;
        v6bVar.p = j;
        yl9 yl9Var = new yl9(i, j, new mb7(this, (byte) 29));
        yl9Var.x = true;
        this.c = yl9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        sv7.f(this.a).b(this, sv7.J3);
        this.b.a();
        this.c.q(false);
        this.e = true;
    }

    public final void b() {
        if (!this.e) {
            return;
        }
        sv7.f(this.a).n(this, sv7.J3);
        this.b.f();
        this.c.i();
        this.e = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dm9 dm9Var;
        if (i == sv7.J3 && objArr[1] == this.b && (dm9Var = this.d) != null) {
            dm9Var.run();
        }
    }
}
