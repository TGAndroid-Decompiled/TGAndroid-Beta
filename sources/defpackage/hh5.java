package defpackage;
public final class hh5 implements ih5 {
    public final boolean[] a;
    public final p7f b;

    public hh5(boolean[] zArr, p7f p7fVar) {
        this.a = zArr;
        this.b = p7fVar;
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
        p7f p7fVar = this.b;
        p7fVar.b.b(4, null, p7fVar.c);
    }

    public final void d(qgc qgcVar) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        p7f p7fVar = this.b;
        v7f.x(p7fVar.a, p7fVar.b, p7fVar.c, qgcVar, p7fVar.d);
    }
}
