package defpackage;
public final class t7d {
    public final u6d a;
    public final u7d[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final a8d g;
    public final boolean h;
    public final boolean i;

    public t7d(u6d u6dVar, u7d[] u7dVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, a8d a8dVar, boolean z, boolean z2) {
        this.g = a8dVar;
        this.h = z;
        this.i = z2;
        this.a = u6dVar;
        this.b = u7dVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (u7d u7dVar : this.b) {
                if (u7dVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
