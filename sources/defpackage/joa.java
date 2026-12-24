package defpackage;
public final class joa extends koa {
    public final coa f;
    public final float g;
    public final float h;
    public final loa i;

    public joa(loa loaVar, coa coaVar, boolean z, boolean z2) {
        float f;
        this.i = loaVar;
        this.b = false;
        this.f = coaVar;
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
        coa coaVar = this.f;
        if (coaVar != null) {
            float f = (this.g * coaVar.d) + coaVar.b;
            float f2 = coaVar.c;
            loa loaVar = this.i;
            loaVar.c(f, (this.h * coaVar.e) + f2, true);
            float[] fArr = loaVar.p;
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
        coa coaVar = this.f;
        float f3 = ((-this.g) * coaVar.d) + coaVar.b;
        float f4 = ((-this.h) * coaVar.e) + coaVar.c;
        loa loaVar = this.i;
        loaVar.c(f, f2, false);
        loaVar.c(f3, f4, true);
        float[] fArr = loaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - coaVar.h;
        coaVar.d = ((float) Math.abs(Math.cos(atan2) * s7f.a(f, f2, f5, f6))) / 2.0f;
        coaVar.e = ((float) Math.abs(Math.sin(atan2) * s7f.a(f, f2, f5, f6))) / 2.0f;
        coaVar.b = (f + f5) / 2.0f;
        coaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < loaVar.m.size(); i++) {
            ((koa) loaVar.m.get(i)).a();
        }
    }
}
