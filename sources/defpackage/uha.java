package defpackage;
public final class uha extends vha {
    public final nha f;
    public final float g;
    public final float h;
    public final wha i;

    public uha(wha whaVar, nha nhaVar, boolean z, boolean z2) {
        float f;
        this.i = whaVar;
        this.b = false;
        this.f = nhaVar;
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
        nha nhaVar = this.f;
        if (nhaVar != null) {
            float f = (this.g * nhaVar.d) + nhaVar.b;
            float f2 = nhaVar.c;
            wha whaVar = this.i;
            whaVar.c(f, (this.h * nhaVar.e) + f2, true);
            float[] fArr = whaVar.p;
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
        nha nhaVar = this.f;
        float f3 = ((-this.g) * nhaVar.d) + nhaVar.b;
        float f4 = ((-this.h) * nhaVar.e) + nhaVar.c;
        wha whaVar = this.i;
        whaVar.c(f, f2, false);
        whaVar.c(f3, f4, true);
        float[] fArr = whaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - nhaVar.h;
        nhaVar.d = ((float) Math.abs(Math.cos(atan2) * wye.a(f, f2, f5, f6))) / 2.0f;
        nhaVar.e = ((float) Math.abs(Math.sin(atan2) * wye.a(f, f2, f5, f6))) / 2.0f;
        nhaVar.b = (f + f5) / 2.0f;
        nhaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < whaVar.m.size(); i++) {
            ((vha) whaVar.m.get(i)).a();
        }
    }
}
