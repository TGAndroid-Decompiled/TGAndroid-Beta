package defpackage;
public final class jma extends mma {
    public final byte f;
    public final nma g;

    public jma(nma nmaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = nmaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        nma nmaVar = this.g;
        switch (b) {
            case 0:
                ema emaVar = nmaVar.h;
                double atan2 = Math.atan2(emaVar.c - emaVar.j, emaVar.b - emaVar.i) + 3.141592653589793d;
                ema emaVar2 = nmaVar.h;
                double d = emaVar2.k / 5.5f;
                this.d = emaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = nmaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                ema emaVar3 = nmaVar.h;
                float f = emaVar3.c;
                this.d = emaVar3.b + emaVar3.d;
                this.e = f;
                return;
            case 2:
                ema emaVar4 = nmaVar.h;
                float min = Math.min(emaVar4.d, emaVar4.e);
                ema emaVar5 = nmaVar.h;
                this.d = (0.95105654f * min) + emaVar5.b;
                this.e = ((-0.309017f) * min) + emaVar5.c;
                return;
            case 3:
                ema emaVar6 = nmaVar.h;
                this.d = emaVar6.b;
                this.e = emaVar6.c - Math.abs(emaVar6.e);
                return;
            case 4:
                ema emaVar7 = nmaVar.h;
                float f2 = emaVar7.i;
                float f3 = emaVar7.j;
                emaVar7.i = f2;
                emaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                ema emaVar8 = nmaVar.h;
                this.d = emaVar8.b;
                this.e = emaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        nma nmaVar = this.g;
        switch (b) {
            case 0:
                ema emaVar = nmaVar.h;
                double atan2 = Math.atan2(emaVar.c - emaVar.j, emaVar.b - emaVar.i) + 1.5707963267948966d;
                ema emaVar2 = nmaVar.h;
                ema emaVar3 = nmaVar.h;
                float f3 = emaVar3.b;
                float f4 = emaVar3.c;
                nmaVar.getClass();
                emaVar3.k = Math.min((p4f.a(emaVar2.b, emaVar2.c, emaVar2.i, emaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                ema emaVar4 = nmaVar.h;
                float a = p4f.a(emaVar4.b, emaVar4.c, f, f2);
                emaVar4.e = a;
                emaVar4.d = a;
                return;
            case 2:
                ema emaVar5 = nmaVar.h;
                float a2 = p4f.a(emaVar5.b, emaVar5.c, f, f2);
                emaVar5.e = a2;
                emaVar5.d = a2;
                ema emaVar6 = nmaVar.h;
                emaVar6.h = (float) ((((float) Math.atan2(emaVar6.c - f2, f - emaVar6.b)) - 0.3141592653589793d) + emaVar6.h);
                a();
                return;
            case 3:
                ema emaVar7 = nmaVar.h;
                emaVar7.h = (float) ((((float) Math.atan2(emaVar7.c - f2, f - emaVar7.b)) - 1.5707963267948966d) + emaVar7.h);
                while (i < nmaVar.m.size()) {
                    mma mmaVar = (mma) nmaVar.m.get(i);
                    if (mmaVar instanceof lma) {
                        mmaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                ema emaVar8 = nmaVar.h;
                emaVar8.i = f;
                emaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = emaVar8.c;
                float f6 = emaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = emaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - emaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + emaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = emaVar8.b;
                float f12 = emaVar8.d;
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
                emaVar8.i = f;
                emaVar8.j = f2;
                return;
        }
        while (i < nmaVar.m.size()) {
            mma mmaVar2 = (mma) nmaVar.m.get(i);
            if (mmaVar2 != this) {
                mmaVar2.a();
            }
            i++;
        }
        ema emaVar9 = nmaVar.h;
        emaVar9.b = f;
        emaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public jma(nma nmaVar, byte b) {
        this.f = b;
        this.g = nmaVar;
    }
}
