package defpackage;
public final class oia extends pia {
    public final hia f;
    public final float g;
    public final float h;
    public final qia i;

    public oia(qia qiaVar, hia hiaVar, boolean z, boolean z2) {
        float f;
        this.i = qiaVar;
        this.b = false;
        this.f = hiaVar;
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
        hia hiaVar = this.f;
        if (hiaVar != null) {
            float f = (this.g * hiaVar.d) + hiaVar.b;
            float f2 = hiaVar.c;
            qia qiaVar = this.i;
            qiaVar.c(f, (this.h * hiaVar.e) + f2, true);
            float[] fArr = qiaVar.p;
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
        hia hiaVar = this.f;
        float f3 = ((-this.g) * hiaVar.d) + hiaVar.b;
        float f4 = ((-this.h) * hiaVar.e) + hiaVar.c;
        qia qiaVar = this.i;
        qiaVar.c(f, f2, false);
        qiaVar.c(f3, f4, true);
        float[] fArr = qiaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - hiaVar.h;
        hiaVar.d = ((float) Math.abs(Math.cos(atan2) * yze.a(f, f2, f5, f6))) / 2.0f;
        hiaVar.e = ((float) Math.abs(Math.sin(atan2) * yze.a(f, f2, f5, f6))) / 2.0f;
        hiaVar.b = (f + f5) / 2.0f;
        hiaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < qiaVar.m.size(); i++) {
            ((pia) qiaVar.m.get(i)).a();
        }
    }
}
