package defpackage;
public final class gi9 implements jr7 {
    public final int a;
    public final z1b b;
    public final zh9 c;
    public ei9 d;
    public boolean e;

    public gi9(int i, long j) {
        this.a = i;
        z1b z1bVar = new z1b(i, 0L, false);
        this.b = z1bVar;
        z1bVar.p = j;
        zh9 zh9Var = new zh9(i, j, new vl7(this, (byte) 28));
        zh9Var.y = true;
        this.c = zh9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        nr7.f(this.a).b(this, nr7.H3);
        this.b.a();
        this.c.o(false);
        this.e = true;
    }

    public final void b() {
        if (!this.e) {
            return;
        }
        nr7.f(this.a).n(this, nr7.H3);
        this.b.f();
        this.c.i();
        this.e = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ei9 ei9Var;
        if (i == nr7.H3 && objArr[1] == this.b && (ei9Var = this.d) != null) {
            ei9Var.run();
        }
    }
}
