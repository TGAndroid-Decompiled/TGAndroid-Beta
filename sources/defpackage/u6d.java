package defpackage;
public final class u6d {
    public final x5d a;
    public final v6d[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final b7d g;
    public final boolean h;
    public final boolean i;

    public u6d(x5d x5dVar, v6d[] v6dVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, b7d b7dVar, boolean z, boolean z2) {
        this.g = b7dVar;
        this.h = z;
        this.i = z2;
        this.a = x5dVar;
        this.b = v6dVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (v6d v6dVar : this.b) {
                if (v6dVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
