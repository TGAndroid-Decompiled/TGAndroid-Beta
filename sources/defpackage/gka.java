package defpackage;
public final class gka extends hka {
    public final zja f;
    public final float g;
    public final float h;
    public final ika i;

    public gka(ika ikaVar, zja zjaVar, boolean z, boolean z2) {
        float f;
        this.i = ikaVar;
        this.b = false;
        this.f = zjaVar;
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
        zja zjaVar = this.f;
        if (zjaVar != null) {
            float f = (this.g * zjaVar.d) + zjaVar.b;
            float f2 = zjaVar.c;
            ika ikaVar = this.i;
            ikaVar.c(f, (this.h * zjaVar.e) + f2, true);
            float[] fArr = ikaVar.p;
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
        zja zjaVar = this.f;
        float f3 = ((-this.g) * zjaVar.d) + zjaVar.b;
        float f4 = ((-this.h) * zjaVar.e) + zjaVar.c;
        ika ikaVar = this.i;
        ikaVar.c(f, f2, false);
        ikaVar.c(f3, f4, true);
        float[] fArr = ikaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - zjaVar.h;
        zjaVar.d = ((float) Math.abs(Math.cos(atan2) * s1f.a(f, f2, f5, f6))) / 2.0f;
        zjaVar.e = ((float) Math.abs(Math.sin(atan2) * s1f.a(f, f2, f5, f6))) / 2.0f;
        zjaVar.b = (f + f5) / 2.0f;
        zjaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < ikaVar.m.size(); i++) {
            ((hka) ikaVar.m.get(i)).a();
        }
    }
}
