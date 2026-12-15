package defpackage;
public final class ima extends jma {
    public final bma f;
    public final float g;
    public final float h;
    public final kma i;

    public ima(kma kmaVar, bma bmaVar, boolean z, boolean z2) {
        float f;
        this.i = kmaVar;
        this.b = false;
        this.f = bmaVar;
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
        bma bmaVar = this.f;
        if (bmaVar != null) {
            float f = (this.g * bmaVar.d) + bmaVar.b;
            float f2 = bmaVar.c;
            kma kmaVar = this.i;
            kmaVar.c(f, (this.h * bmaVar.e) + f2, true);
            float[] fArr = kmaVar.p;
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
        bma bmaVar = this.f;
        float f3 = ((-this.g) * bmaVar.d) + bmaVar.b;
        float f4 = ((-this.h) * bmaVar.e) + bmaVar.c;
        kma kmaVar = this.i;
        kmaVar.c(f, f2, false);
        kmaVar.c(f3, f4, true);
        float[] fArr = kmaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - bmaVar.h;
        bmaVar.d = ((float) Math.abs(Math.cos(atan2) * l4f.a(f, f2, f5, f6))) / 2.0f;
        bmaVar.e = ((float) Math.abs(Math.sin(atan2) * l4f.a(f, f2, f5, f6))) / 2.0f;
        bmaVar.b = (f + f5) / 2.0f;
        bmaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < kmaVar.m.size(); i++) {
            ((jma) kmaVar.m.get(i)).a();
        }
    }
}
