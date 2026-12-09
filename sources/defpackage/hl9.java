package defpackage;
public final class hl9 implements zu7 {
    public final int a;
    public final j5b b;
    public final al9 c;
    public fl9 d;
    public boolean e;

    public hl9(int i, long j) {
        this.a = i;
        j5b j5bVar = new j5b(i, 0L, false);
        this.b = j5bVar;
        j5bVar.p = j;
        al9 al9Var = new al9(i, j, new io7(this, (byte) 27));
        al9Var.y = true;
        this.c = al9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        dv7.f(this.a).b(this, dv7.J3);
        this.b.a();
        this.c.r(false);
        this.e = true;
    }

    public final void b() {
        if (!this.e) {
            return;
        }
        dv7.f(this.a).n(this, dv7.J3);
        this.b.f();
        this.c.i();
        this.e = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fl9 fl9Var;
        if (i == dv7.J3 && objArr[1] == this.b && (fl9Var = this.d) != null) {
            fl9Var.run();
        }
    }
}
