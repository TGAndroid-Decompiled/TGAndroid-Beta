package defpackage;
public final class gi9 implements kr7 {
    public final int a;
    public final a2b b;
    public final zh9 c;
    public ei9 d;
    public boolean e;

    public gi9(int i, long j) {
        this.a = i;
        a2b a2bVar = new a2b(i, 0L, false);
        this.b = a2bVar;
        a2bVar.p = j;
        zh9 zh9Var = new zh9(i, j, new vl7(this, (byte) 28));
        zh9Var.y = true;
        this.c = zh9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        or7.f(this.a).b(this, or7.H3);
        this.b.a();
        this.c.o(false);
        this.e = true;
    }

    public final void b() {
        if (!this.e) {
            return;
        }
        or7.f(this.a).n(this, or7.H3);
        this.b.f();
        this.c.i();
        this.e = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ei9 ei9Var;
        if (i == or7.H3 && objArr[1] == this.b && (ei9Var = this.d) != null) {
            ei9Var.run();
        }
    }
}
