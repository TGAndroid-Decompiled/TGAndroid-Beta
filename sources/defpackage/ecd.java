package defpackage;
public final class ecd {
    public final ibd a;
    public final fcd[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final lcd g;
    public final boolean h;
    public final boolean i;

    public ecd(ibd ibdVar, fcd[] fcdVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, lcd lcdVar, boolean z, boolean z2) {
        this.g = lcdVar;
        this.h = z;
        this.i = z2;
        this.a = ibdVar;
        this.b = fcdVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (fcd fcdVar : this.b) {
                if (fcdVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
