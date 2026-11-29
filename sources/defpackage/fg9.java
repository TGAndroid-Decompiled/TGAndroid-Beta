package defpackage;
public final class fg9 implements kp7 {
    public final int a;
    public final vza b;
    public final yf9 c;
    public dg9 d;
    public boolean e;

    public fg9(int i, long j) {
        this.a = i;
        vza vzaVar = new vza(i, 0L, false);
        this.b = vzaVar;
        vzaVar.p = j;
        yf9 yf9Var = new yf9(i, j, new nk7(this, (byte) 28));
        yf9Var.y = true;
        this.c = yf9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        op7.f(this.a).b(this, op7.H3);
        this.b.a();
        this.c.o(false);
        this.e = true;
    }

    public final void b() {
        if (!this.e) {
            return;
        }
        op7.f(this.a).n(this, op7.H3);
        this.b.f();
        this.c.i();
        this.e = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dg9 dg9Var;
        if (i == op7.H3 && objArr[1] == this.b && (dg9Var = this.d) != null) {
            dg9Var.run();
        }
    }
}
