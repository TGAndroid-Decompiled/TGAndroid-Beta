package defpackage;
public final class s7d {
    public final t6d a;
    public final t7d[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final z7d g;
    public final boolean h;
    public final boolean i;

    public s7d(t6d t6dVar, t7d[] t7dVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, z7d z7dVar, boolean z, boolean z2) {
        this.g = z7dVar;
        this.h = z;
        this.i = z2;
        this.a = t6dVar;
        this.b = t7dVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (t7d t7dVar : this.b) {
                if (t7dVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
