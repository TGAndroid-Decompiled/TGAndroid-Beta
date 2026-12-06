package defpackage;
public final class o9d {
    public final r8d a;
    public final p9d[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final v9d g;
    public final boolean h;
    public final boolean i;

    public o9d(r8d r8dVar, p9d[] p9dVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, v9d v9dVar, boolean z, boolean z2) {
        this.g = v9dVar;
        this.h = z;
        this.i = z2;
        this.a = r8dVar;
        this.b = p9dVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (p9d p9dVar : this.b) {
                if (p9dVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
