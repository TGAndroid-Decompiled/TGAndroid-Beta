package defpackage;
public final class fma extends gma {
    public final yla f;
    public final float g;
    public final float h;
    public final hma i;

    public fma(hma hmaVar, yla ylaVar, boolean z, boolean z2) {
        float f;
        this.i = hmaVar;
        this.b = false;
        this.f = ylaVar;
        if (z) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        this.g = f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override
    public final void a() {
        yla ylaVar = this.f;
        if (ylaVar != null) {
            float f = (this.g * ylaVar.d) + ylaVar.b;
            float f2 = ylaVar.c;
            hma hmaVar = this.i;
            hmaVar.c(f, (this.h * ylaVar.e) + f2, true);
            float[] fArr = hmaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        yla ylaVar = this.f;
        float f3 = ((-this.g) * ylaVar.d) + ylaVar.b;
        float f4 = ((-this.h) * ylaVar.e) + ylaVar.c;
        hma hmaVar = this.i;
        hmaVar.c(f, f2, false);
        hmaVar.c(f3, f4, true);
        float[] fArr = hmaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - ylaVar.h;
        ylaVar.d = ((float) Math.abs(Math.cos(atan2) * b4f.a(f, f2, f5, f6))) / 2.0f;
        ylaVar.e = ((float) Math.abs(Math.sin(atan2) * b4f.a(f, f2, f5, f6))) / 2.0f;
        ylaVar.b = (f + f5) / 2.0f;
        ylaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < hmaVar.m.size(); i++) {
            ((gma) hmaVar.m.get(i)).a();
        }
    }
}
