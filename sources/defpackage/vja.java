package defpackage;
public final class vja extends wja {
    public final oja f;
    public final float g;
    public final float h;
    public final xja i;

    public vja(xja xjaVar, oja ojaVar, boolean z, boolean z2) {
        float f;
        this.i = xjaVar;
        this.b = false;
        this.f = ojaVar;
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
        oja ojaVar = this.f;
        if (ojaVar != null) {
            float f = (this.g * ojaVar.d) + ojaVar.b;
            float f2 = ojaVar.c;
            xja xjaVar = this.i;
            xjaVar.c(f, (this.h * ojaVar.e) + f2, true);
            float[] fArr = xjaVar.p;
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
        oja ojaVar = this.f;
        float f3 = ((-this.g) * ojaVar.d) + ojaVar.b;
        float f4 = ((-this.h) * ojaVar.e) + ojaVar.c;
        xja xjaVar = this.i;
        xjaVar.c(f, f2, false);
        xjaVar.c(f3, f4, true);
        float[] fArr = xjaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - ojaVar.h;
        ojaVar.d = ((float) Math.abs(Math.cos(atan2) * o1f.a(f, f2, f5, f6))) / 2.0f;
        ojaVar.e = ((float) Math.abs(Math.sin(atan2) * o1f.a(f, f2, f5, f6))) / 2.0f;
        ojaVar.b = (f + f5) / 2.0f;
        ojaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < xjaVar.m.size(); i++) {
            ((wja) xjaVar.m.get(i)).a();
        }
    }
}
