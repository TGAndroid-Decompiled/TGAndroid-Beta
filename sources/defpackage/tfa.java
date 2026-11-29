package defpackage;
public final class tfa extends ufa {
    public final mfa f;
    public final float g;
    public final float h;
    public final vfa i;

    public tfa(vfa vfaVar, mfa mfaVar, boolean z, boolean z2) {
        float f;
        this.i = vfaVar;
        this.b = false;
        this.f = mfaVar;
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
        mfa mfaVar = this.f;
        if (mfaVar != null) {
            float f = (this.g * mfaVar.d) + mfaVar.b;
            float f2 = mfaVar.c;
            vfa vfaVar = this.i;
            vfaVar.c(f, (this.h * mfaVar.e) + f2, true);
            float[] fArr = vfaVar.p;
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
        mfa mfaVar = this.f;
        float f3 = ((-this.g) * mfaVar.d) + mfaVar.b;
        float f4 = ((-this.h) * mfaVar.e) + mfaVar.c;
        vfa vfaVar = this.i;
        vfaVar.c(f, f2, false);
        vfaVar.c(f3, f4, true);
        float[] fArr = vfaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - mfaVar.h;
        mfaVar.d = ((float) Math.abs(Math.cos(atan2) * nwe.a(f, f2, f5, f6))) / 2.0f;
        mfaVar.e = ((float) Math.abs(Math.sin(atan2) * nwe.a(f, f2, f5, f6))) / 2.0f;
        mfaVar.b = (f + f5) / 2.0f;
        mfaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < vfaVar.m.size(); i++) {
            ((ufa) vfaVar.m.get(i)).a();
        }
    }
}
