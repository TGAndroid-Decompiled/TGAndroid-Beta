package defpackage;
public final class vka extends wka {
    public final oka f;
    public final float g;
    public final float h;
    public final xka i;

    public vka(xka xkaVar, oka okaVar, boolean z, boolean z2) {
        float f;
        this.i = xkaVar;
        this.b = false;
        this.f = okaVar;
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
        oka okaVar = this.f;
        if (okaVar != null) {
            float f = (this.g * okaVar.d) + okaVar.b;
            float f2 = okaVar.c;
            xka xkaVar = this.i;
            xkaVar.c(f, (this.h * okaVar.e) + f2, true);
            float[] fArr = xkaVar.p;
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
        oka okaVar = this.f;
        float f3 = ((-this.g) * okaVar.d) + okaVar.b;
        float f4 = ((-this.h) * okaVar.e) + okaVar.c;
        xka xkaVar = this.i;
        xkaVar.c(f, f2, false);
        xkaVar.c(f3, f4, true);
        float[] fArr = xkaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - okaVar.h;
        okaVar.d = ((float) Math.abs(Math.cos(atan2) * e2f.a(f, f2, f5, f6))) / 2.0f;
        okaVar.e = ((float) Math.abs(Math.sin(atan2) * e2f.a(f, f2, f5, f6))) / 2.0f;
        okaVar.b = (f + f5) / 2.0f;
        okaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < xkaVar.m.size(); i++) {
            ((wka) xkaVar.m.get(i)).a();
        }
    }
}
