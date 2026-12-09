package defpackage;
public final class cla extends dla {
    public final uka f;
    public final float g;
    public final float h;
    public final ela i;

    public cla(ela elaVar, uka ukaVar, boolean z, boolean z2) {
        float f;
        this.i = elaVar;
        this.b = false;
        this.f = ukaVar;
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
        uka ukaVar = this.f;
        if (ukaVar != null) {
            float f = (this.g * ukaVar.d) + ukaVar.b;
            float f2 = ukaVar.c;
            ela elaVar = this.i;
            elaVar.c(f, (this.h * ukaVar.e) + f2, true);
            float[] fArr = elaVar.p;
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
        uka ukaVar = this.f;
        float f3 = ((-this.g) * ukaVar.d) + ukaVar.b;
        float f4 = ((-this.h) * ukaVar.e) + ukaVar.c;
        ela elaVar = this.i;
        elaVar.c(f, f2, false);
        elaVar.c(f3, f4, true);
        float[] fArr = elaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - ukaVar.h;
        ukaVar.d = ((float) Math.abs(Math.cos(atan2) * n2f.a(f, f2, f5, f6))) / 2.0f;
        ukaVar.e = ((float) Math.abs(Math.sin(atan2) * n2f.a(f, f2, f5, f6))) / 2.0f;
        ukaVar.b = (f + f5) / 2.0f;
        ukaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < elaVar.m.size(); i++) {
            ((dla) elaVar.m.get(i)).a();
        }
    }
}
