package defpackage;
public final class i4d {
    public final k3d a;
    public final j4d[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final p4d g;
    public final boolean h;
    public final boolean i;

    public i4d(k3d k3dVar, j4d[] j4dVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, p4d p4dVar, boolean z, boolean z2) {
        this.g = p4dVar;
        this.h = z;
        this.i = z2;
        this.a = k3dVar;
        this.b = j4dVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (j4d j4dVar : this.b) {
                if (j4dVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
