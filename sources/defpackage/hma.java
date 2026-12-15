package defpackage;
public final class hma extends kma {
    public final byte f;
    public final lma g;

    public hma(lma lmaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = lmaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        lma lmaVar = this.g;
        switch (b) {
            case 0:
                cma cmaVar = lmaVar.h;
                double atan2 = Math.atan2(cmaVar.c - cmaVar.j, cmaVar.b - cmaVar.i) + 3.141592653589793d;
                cma cmaVar2 = lmaVar.h;
                double d = cmaVar2.k / 5.5f;
                this.d = cmaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = lmaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                cma cmaVar3 = lmaVar.h;
                float f = cmaVar3.c;
                this.d = cmaVar3.b + cmaVar3.d;
                this.e = f;
                return;
            case 2:
                cma cmaVar4 = lmaVar.h;
                float min = Math.min(cmaVar4.d, cmaVar4.e);
                cma cmaVar5 = lmaVar.h;
                this.d = (0.95105654f * min) + cmaVar5.b;
                this.e = ((-0.309017f) * min) + cmaVar5.c;
                return;
            case 3:
                cma cmaVar6 = lmaVar.h;
                this.d = cmaVar6.b;
                this.e = cmaVar6.c - Math.abs(cmaVar6.e);
                return;
            case 4:
                cma cmaVar7 = lmaVar.h;
                float f2 = cmaVar7.i;
                float f3 = cmaVar7.j;
                cmaVar7.i = f2;
                cmaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                cma cmaVar8 = lmaVar.h;
                this.d = cmaVar8.b;
                this.e = cmaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        lma lmaVar = this.g;
        switch (b) {
            case 0:
                cma cmaVar = lmaVar.h;
                double atan2 = Math.atan2(cmaVar.c - cmaVar.j, cmaVar.b - cmaVar.i) + 1.5707963267948966d;
                cma cmaVar2 = lmaVar.h;
                cma cmaVar3 = lmaVar.h;
                float f3 = cmaVar3.b;
                float f4 = cmaVar3.c;
                lmaVar.getClass();
                cmaVar3.k = Math.min((n4f.a(cmaVar2.b, cmaVar2.c, cmaVar2.i, cmaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                cma cmaVar4 = lmaVar.h;
                float a = n4f.a(cmaVar4.b, cmaVar4.c, f, f2);
                cmaVar4.e = a;
                cmaVar4.d = a;
                return;
            case 2:
                cma cmaVar5 = lmaVar.h;
                float a2 = n4f.a(cmaVar5.b, cmaVar5.c, f, f2);
                cmaVar5.e = a2;
                cmaVar5.d = a2;
                cma cmaVar6 = lmaVar.h;
                cmaVar6.h = (float) ((((float) Math.atan2(cmaVar6.c - f2, f - cmaVar6.b)) - 0.3141592653589793d) + cmaVar6.h);
                a();
                return;
            case 3:
                cma cmaVar7 = lmaVar.h;
                cmaVar7.h = (float) ((((float) Math.atan2(cmaVar7.c - f2, f - cmaVar7.b)) - 1.5707963267948966d) + cmaVar7.h);
                while (i < lmaVar.m.size()) {
                    kma kmaVar = (kma) lmaVar.m.get(i);
                    if (kmaVar instanceof jma) {
                        kmaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                cma cmaVar8 = lmaVar.h;
                cmaVar8.i = f;
                cmaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = cmaVar8.c;
                float f6 = cmaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = cmaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - cmaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + cmaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = cmaVar8.b;
                float f12 = cmaVar8.d;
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
                cmaVar8.i = f;
                cmaVar8.j = f2;
                return;
        }
        while (i < lmaVar.m.size()) {
            kma kmaVar2 = (kma) lmaVar.m.get(i);
            if (kmaVar2 != this) {
                kmaVar2.a();
            }
            i++;
        }
        cma cmaVar9 = lmaVar.h;
        cmaVar9.b = f;
        cmaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public hma(lma lmaVar, byte b) {
        this.f = b;
        this.g = lmaVar;
    }
}
