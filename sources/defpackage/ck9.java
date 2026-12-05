package defpackage;
public final class ck9 implements nt7 {
    public final int a;
    public final f4b b;
    public final vj9 c;
    public ak9 d;
    public boolean e;

    public ck9(int i, long j) {
        this.a = i;
        f4b f4bVar = new f4b(i, 0L, false);
        this.b = f4bVar;
        f4bVar.p = j;
        vj9 vj9Var = new vj9(i, j, new wm7(this, (byte) 27));
        vj9Var.y = true;
        this.c = vj9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        rt7.f(this.a).b(this, rt7.J3);
        this.b.a();
        this.c.o(false);
        this.e = true;
    }

    public final void b() {
        if (!this.e) {
            return;
        }
        rt7.f(this.a).n(this, rt7.J3);
        this.b.f();
        this.c.i();
        this.e = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ak9 ak9Var;
        if (i == rt7.J3 && objArr[1] == this.b && (ak9Var = this.d) != null) {
            ak9Var.run();
        }
    }
}
