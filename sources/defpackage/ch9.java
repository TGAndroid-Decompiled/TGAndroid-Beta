package defpackage;
public final class ch9 implements hq7 {
    public final int a;
    public final v0b b;
    public final vg9 c;
    public ah9 d;
    public boolean e;

    public ch9(int i, long j) {
        this.a = i;
        v0b v0bVar = new v0b(i, 0L, false);
        this.b = v0bVar;
        v0bVar.p = j;
        vg9 vg9Var = new vg9(i, j, new uk7(this, (byte) 28));
        vg9Var.y = true;
        this.c = vg9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        lq7.f(this.a).b(this, lq7.H3);
        this.b.a();
        this.c.o(false);
        this.e = true;
    }

    public final void b() {
        if (!this.e) {
            return;
        }
        lq7.f(this.a).n(this, lq7.H3);
        this.b.f();
        this.c.i();
        this.e = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ah9 ah9Var;
        if (i == lq7.H3 && objArr[1] == this.b && (ah9Var = this.d) != null) {
            ah9Var.run();
        }
    }
}
