package defpackage;
public final class rfa extends ufa {
    public final byte f;
    public final vfa g;

    public rfa(vfa vfaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = vfaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        vfa vfaVar = this.g;
        switch (b) {
            case 0:
                mfa mfaVar = vfaVar.h;
                double atan2 = Math.atan2(mfaVar.c - mfaVar.j, mfaVar.b - mfaVar.i) + 3.141592653589793d;
                mfa mfaVar2 = vfaVar.h;
                double d = mfaVar2.k / 5.5f;
                this.d = mfaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = vfaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                mfa mfaVar3 = vfaVar.h;
                float f = mfaVar3.c;
                this.d = mfaVar3.b + mfaVar3.d;
                this.e = f;
                return;
            case 2:
                mfa mfaVar4 = vfaVar.h;
                float min = Math.min(mfaVar4.d, mfaVar4.e);
                mfa mfaVar5 = vfaVar.h;
                this.d = (0.95105654f * min) + mfaVar5.b;
                this.e = ((-0.309017f) * min) + mfaVar5.c;
                return;
            case 3:
                mfa mfaVar6 = vfaVar.h;
                this.d = mfaVar6.b;
                this.e = mfaVar6.c - Math.abs(mfaVar6.e);
                return;
            case 4:
                mfa mfaVar7 = vfaVar.h;
                float f2 = mfaVar7.i;
                float f3 = mfaVar7.j;
                mfaVar7.i = f2;
                mfaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                mfa mfaVar8 = vfaVar.h;
                this.d = mfaVar8.b;
                this.e = mfaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        vfa vfaVar = this.g;
        switch (b) {
            case 0:
                mfa mfaVar = vfaVar.h;
                double atan2 = Math.atan2(mfaVar.c - mfaVar.j, mfaVar.b - mfaVar.i) + 1.5707963267948966d;
                mfa mfaVar2 = vfaVar.h;
                mfa mfaVar3 = vfaVar.h;
                float f3 = mfaVar3.b;
                float f4 = mfaVar3.c;
                vfaVar.getClass();
                mfaVar3.k = Math.min((nwe.a(mfaVar2.b, mfaVar2.c, mfaVar2.i, mfaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                mfa mfaVar4 = vfaVar.h;
                float a = nwe.a(mfaVar4.b, mfaVar4.c, f, f2);
                mfaVar4.e = a;
                mfaVar4.d = a;
                return;
            case 2:
                mfa mfaVar5 = vfaVar.h;
                float a2 = nwe.a(mfaVar5.b, mfaVar5.c, f, f2);
                mfaVar5.e = a2;
                mfaVar5.d = a2;
                mfa mfaVar6 = vfaVar.h;
                mfaVar6.h = (float) ((((float) Math.atan2(mfaVar6.c - f2, f - mfaVar6.b)) - 0.3141592653589793d) + mfaVar6.h);
                a();
                return;
            case 3:
                mfa mfaVar7 = vfaVar.h;
                mfaVar7.h = (float) ((((float) Math.atan2(mfaVar7.c - f2, f - mfaVar7.b)) - 1.5707963267948966d) + mfaVar7.h);
                while (i < vfaVar.m.size()) {
                    ufa ufaVar = (ufa) vfaVar.m.get(i);
                    if (ufaVar instanceof tfa) {
                        ufaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                mfa mfaVar8 = vfaVar.h;
                mfaVar8.i = f;
                mfaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = mfaVar8.c;
                float f6 = mfaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = mfaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - mfaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + mfaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = mfaVar8.b;
                float f12 = mfaVar8.d;
                if (f > f11 - f12 && f < f11 + f12) {
                    if (f2 <= f5 && i2 > 0) {
                        this.e = f7;
                        f2 = f7;
                    } else if (f2 > f5) {
                        float f13 = f5 + f6;
                        if (f2 < f13) {
                            this.e = f13;
                            f2 = f13;
                        }
                    }
                }
                mfaVar8.i = f;
                mfaVar8.j = f2;
                return;
        }
        while (i < vfaVar.m.size()) {
            ufa ufaVar2 = (ufa) vfaVar.m.get(i);
            if (ufaVar2 != this) {
                ufaVar2.a();
            }
            i++;
        }
        mfa mfaVar9 = vfaVar.h;
        mfaVar9.b = f;
        mfaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public rfa(vfa vfaVar, byte b) {
        this.f = b;
        this.g = vfaVar;
    }
}
