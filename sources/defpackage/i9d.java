package defpackage;
public final class i9d {
    public final k8d a;
    public final j9d[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final p9d g;
    public final boolean h;
    public final boolean i;

    public i9d(k8d k8dVar, j9d[] j9dVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, p9d p9dVar, boolean z, boolean z2) {
        this.g = p9dVar;
        this.h = z;
        this.i = z2;
        this.a = k8dVar;
        this.b = j9dVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (j9d j9dVar : this.b) {
                if (j9dVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
