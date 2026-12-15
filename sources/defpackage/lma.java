package defpackage;
public final class lma extends mma {
    public final ema f;
    public final float g;
    public final float h;
    public final nma i;

    public lma(nma nmaVar, ema emaVar, boolean z, boolean z2) {
        float f;
        this.i = nmaVar;
        this.b = false;
        this.f = emaVar;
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
        ema emaVar = this.f;
        if (emaVar != null) {
            float f = (this.g * emaVar.d) + emaVar.b;
            float f2 = emaVar.c;
            nma nmaVar = this.i;
            nmaVar.c(f, (this.h * emaVar.e) + f2, true);
            float[] fArr = nmaVar.p;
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
        ema emaVar = this.f;
        float f3 = ((-this.g) * emaVar.d) + emaVar.b;
        float f4 = ((-this.h) * emaVar.e) + emaVar.c;
        nma nmaVar = this.i;
        nmaVar.c(f, f2, false);
        nmaVar.c(f3, f4, true);
        float[] fArr = nmaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - emaVar.h;
        emaVar.d = ((float) Math.abs(Math.cos(atan2) * p4f.a(f, f2, f5, f6))) / 2.0f;
        emaVar.e = ((float) Math.abs(Math.sin(atan2) * p4f.a(f, f2, f5, f6))) / 2.0f;
        emaVar.b = (f + f5) / 2.0f;
        emaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < nmaVar.m.size(); i++) {
            ((mma) nmaVar.m.get(i)).a();
        }
    }
}
