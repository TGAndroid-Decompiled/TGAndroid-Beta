package defpackage;
public final class nia extends oia {
    public final gia f;
    public final float g;
    public final float h;
    public final pia i;

    public nia(pia piaVar, gia giaVar, boolean z, boolean z2) {
        float f;
        this.i = piaVar;
        this.b = false;
        this.f = giaVar;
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
        gia giaVar = this.f;
        if (giaVar != null) {
            float f = (this.g * giaVar.d) + giaVar.b;
            float f2 = giaVar.c;
            pia piaVar = this.i;
            piaVar.c(f, (this.h * giaVar.e) + f2, true);
            float[] fArr = piaVar.p;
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
        gia giaVar = this.f;
        float f3 = ((-this.g) * giaVar.d) + giaVar.b;
        float f4 = ((-this.h) * giaVar.e) + giaVar.c;
        pia piaVar = this.i;
        piaVar.c(f, f2, false);
        piaVar.c(f3, f4, true);
        float[] fArr = piaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - giaVar.h;
        giaVar.d = ((float) Math.abs(Math.cos(atan2) * xze.a(f, f2, f5, f6))) / 2.0f;
        giaVar.e = ((float) Math.abs(Math.sin(atan2) * xze.a(f, f2, f5, f6))) / 2.0f;
        giaVar.b = (f + f5) / 2.0f;
        giaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < piaVar.m.size(); i++) {
            ((oia) piaVar.m.get(i)).a();
        }
    }
}
