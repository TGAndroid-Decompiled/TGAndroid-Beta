package defpackage;
public final class rva extends sva {
    public final kva f;
    public final float g;
    public final float h;
    public final tva i;

    public rva(tva tvaVar, kva kvaVar, boolean z, boolean z2) {
        float f;
        this.i = tvaVar;
        this.b = false;
        this.f = kvaVar;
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
        kva kvaVar = this.f;
        if (kvaVar != null) {
            float f = (this.g * kvaVar.d) + kvaVar.b;
            float f2 = kvaVar.c;
            tva tvaVar = this.i;
            tvaVar.c(f, (this.h * kvaVar.e) + f2, true);
            float[] fArr = tvaVar.p;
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
        kva kvaVar = this.f;
        float f3 = ((-this.g) * kvaVar.d) + kvaVar.b;
        float f4 = ((-this.h) * kvaVar.e) + kvaVar.c;
        tva tvaVar = this.i;
        tvaVar.c(f, f2, false);
        tvaVar.c(f3, f4, true);
        float[] fArr = tvaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - kvaVar.h;
        kvaVar.d = ((float) Math.abs(Math.cos(atan2) * w0h.a(f, f2, f5, f6))) / 2.0f;
        kvaVar.e = ((float) Math.abs(Math.sin(atan2) * w0h.a(f, f2, f5, f6))) / 2.0f;
        kvaVar.b = (f + f5) / 2.0f;
        kvaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < tvaVar.m.size(); i++) {
            ((sva) tvaVar.m.get(i)).a();
        }
    }
}
