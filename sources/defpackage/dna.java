package defpackage;
public final class dna extends ena {
    public final vma f;
    public final float g;
    public final float h;
    public final fna i;

    public dna(fna fnaVar, vma vmaVar, boolean z, boolean z2) {
        float f;
        this.i = fnaVar;
        this.b = false;
        this.f = vmaVar;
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
        vma vmaVar = this.f;
        if (vmaVar != null) {
            float f = (this.g * vmaVar.d) + vmaVar.b;
            float f2 = vmaVar.c;
            fna fnaVar = this.i;
            fnaVar.c(f, (this.h * vmaVar.e) + f2, true);
            float[] fArr = fnaVar.p;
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
        vma vmaVar = this.f;
        float f3 = ((-this.g) * vmaVar.d) + vmaVar.b;
        float f4 = ((-this.h) * vmaVar.e) + vmaVar.c;
        fna fnaVar = this.i;
        fnaVar.c(f, f2, false);
        fnaVar.c(f3, f4, true);
        float[] fArr = fnaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - vmaVar.h;
        vmaVar.d = ((float) Math.abs(Math.cos(atan2) * lvh.a(f, f2, f5, f6))) / 2.0f;
        vmaVar.e = ((float) Math.abs(Math.sin(atan2) * lvh.a(f, f2, f5, f6))) / 2.0f;
        vmaVar.b = (f + f5) / 2.0f;
        vmaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < fnaVar.m.size(); i++) {
            ((ena) fnaVar.m.get(i)).a();
        }
    }
}
