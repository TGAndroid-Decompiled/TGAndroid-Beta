package defpackage;
public final class dd5 implements ed5 {
    public final boolean[] a;
    public final ayf b;

    public dd5(boolean[] zArr, ayf ayfVar) {
        this.a = zArr;
        this.b = ayfVar;
    }

    @Override
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override
    public final void b() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.b();
    }

    public final void c() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ayf ayfVar = this.b;
        ayfVar.b.b(4, null, ayfVar.c);
    }

    public final void d(t2d t2dVar) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ayf ayfVar = this.b;
        fyf.x(ayfVar.a, ayfVar.b, ayfVar.c, t2dVar, ayfVar.d);
    }
}
