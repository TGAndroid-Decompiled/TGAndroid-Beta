package defpackage;
public final class t6d {
    public final v5d a;
    public final u6d[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final a7d g;
    public final boolean h;
    public final boolean i;

    public t6d(v5d v5dVar, u6d[] u6dVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, a7d a7dVar, boolean z, boolean z2) {
        this.g = a7dVar;
        this.h = z;
        this.i = z2;
        this.a = v5dVar;
        this.b = u6dVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (u6d u6dVar : this.b) {
                if (u6dVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
