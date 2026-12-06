package defpackage;
public final class eka extends hka {
    public final byte f;
    public final ika g;

    public eka(ika ikaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = ikaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        ika ikaVar = this.g;
        switch (b) {
            case 0:
                zja zjaVar = ikaVar.h;
                double atan2 = Math.atan2(zjaVar.c - zjaVar.j, zjaVar.b - zjaVar.i) + 3.141592653589793d;
                zja zjaVar2 = ikaVar.h;
                double d = zjaVar2.k / 5.5f;
                this.d = zjaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = ikaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                zja zjaVar3 = ikaVar.h;
                float f = zjaVar3.c;
                this.d = zjaVar3.b + zjaVar3.d;
                this.e = f;
                return;
            case 2:
                zja zjaVar4 = ikaVar.h;
                float min = Math.min(zjaVar4.d, zjaVar4.e);
                zja zjaVar5 = ikaVar.h;
                this.d = (0.95105654f * min) + zjaVar5.b;
                this.e = ((-0.309017f) * min) + zjaVar5.c;
                return;
            case 3:
                zja zjaVar6 = ikaVar.h;
                this.d = zjaVar6.b;
                this.e = zjaVar6.c - Math.abs(zjaVar6.e);
                return;
            case 4:
                zja zjaVar7 = ikaVar.h;
                float f2 = zjaVar7.i;
                float f3 = zjaVar7.j;
                zjaVar7.i = f2;
                zjaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                zja zjaVar8 = ikaVar.h;
                this.d = zjaVar8.b;
                this.e = zjaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        ika ikaVar = this.g;
        switch (b) {
            case 0:
                zja zjaVar = ikaVar.h;
                double atan2 = Math.atan2(zjaVar.c - zjaVar.j, zjaVar.b - zjaVar.i) + 1.5707963267948966d;
                zja zjaVar2 = ikaVar.h;
                zja zjaVar3 = ikaVar.h;
                float f3 = zjaVar3.b;
                float f4 = zjaVar3.c;
                ikaVar.getClass();
                zjaVar3.k = Math.min((s1f.a(zjaVar2.b, zjaVar2.c, zjaVar2.i, zjaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                zja zjaVar4 = ikaVar.h;
                float a = s1f.a(zjaVar4.b, zjaVar4.c, f, f2);
                zjaVar4.e = a;
                zjaVar4.d = a;
                return;
            case 2:
                zja zjaVar5 = ikaVar.h;
                float a2 = s1f.a(zjaVar5.b, zjaVar5.c, f, f2);
                zjaVar5.e = a2;
                zjaVar5.d = a2;
                zja zjaVar6 = ikaVar.h;
                zjaVar6.h = (float) ((((float) Math.atan2(zjaVar6.c - f2, f - zjaVar6.b)) - 0.3141592653589793d) + zjaVar6.h);
                a();
                return;
            case 3:
                zja zjaVar7 = ikaVar.h;
                zjaVar7.h = (float) ((((float) Math.atan2(zjaVar7.c - f2, f - zjaVar7.b)) - 1.5707963267948966d) + zjaVar7.h);
                while (i < ikaVar.m.size()) {
                    hka hkaVar = (hka) ikaVar.m.get(i);
                    if (hkaVar instanceof gka) {
                        hkaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                zja zjaVar8 = ikaVar.h;
                zjaVar8.i = f;
                zjaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = zjaVar8.c;
                float f6 = zjaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = zjaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - zjaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + zjaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = zjaVar8.b;
                float f12 = zjaVar8.d;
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
                zjaVar8.i = f;
                zjaVar8.j = f2;
                return;
        }
        while (i < ikaVar.m.size()) {
            hka hkaVar2 = (hka) ikaVar.m.get(i);
            if (hkaVar2 != this) {
                hkaVar2.a();
            }
            i++;
        }
        zja zjaVar9 = ikaVar.h;
        zjaVar9.b = f;
        zjaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public eka(ika ikaVar, byte b) {
        this.f = b;
        this.g = ikaVar;
    }
}
