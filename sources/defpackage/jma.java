package defpackage;
public final class jma extends kma {
    public final cma f;
    public final float g;
    public final float h;
    public final lma i;

    public jma(lma lmaVar, cma cmaVar, boolean z, boolean z2) {
        float f;
        this.i = lmaVar;
        this.b = false;
        this.f = cmaVar;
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
        cma cmaVar = this.f;
        if (cmaVar != null) {
            float f = (this.g * cmaVar.d) + cmaVar.b;
            float f2 = cmaVar.c;
            lma lmaVar = this.i;
            lmaVar.c(f, (this.h * cmaVar.e) + f2, true);
            float[] fArr = lmaVar.p;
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
        cma cmaVar = this.f;
        float f3 = ((-this.g) * cmaVar.d) + cmaVar.b;
        float f4 = ((-this.h) * cmaVar.e) + cmaVar.c;
        lma lmaVar = this.i;
        lmaVar.c(f, f2, false);
        lmaVar.c(f3, f4, true);
        float[] fArr = lmaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - cmaVar.h;
        cmaVar.d = ((float) Math.abs(Math.cos(atan2) * n4f.a(f, f2, f5, f6))) / 2.0f;
        cmaVar.e = ((float) Math.abs(Math.sin(atan2) * n4f.a(f, f2, f5, f6))) / 2.0f;
        cmaVar.b = (f + f5) / 2.0f;
        cmaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < lmaVar.m.size(); i++) {
            ((kma) lmaVar.m.get(i)).a();
        }
    }
}
