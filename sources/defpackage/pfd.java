package defpackage;
public final class pfd {
    public final red a;
    public final qfd[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final wfd g;
    public final boolean h;
    public final boolean i;

    public pfd(red redVar, qfd[] qfdVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, wfd wfdVar, boolean z, boolean z2) {
        this.g = wfdVar;
        this.h = z;
        this.i = z2;
        this.a = redVar;
        this.b = qfdVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (qfd qfdVar : this.b) {
                if (qfdVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
