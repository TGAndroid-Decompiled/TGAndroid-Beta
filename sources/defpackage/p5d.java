package defpackage;
public final class p5d {
    public final s4d a;
    public final q5d[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final w5d g;
    public final boolean h;
    public final boolean i;

    public p5d(s4d s4dVar, q5d[] q5dVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, w5d w5dVar, boolean z, boolean z2) {
        this.g = w5dVar;
        this.h = z;
        this.i = z2;
        this.a = s4dVar;
        this.b = q5dVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (q5d q5dVar : this.b) {
                if (q5dVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
