package defpackage;
public final class qga extends tga {
    public final byte f;
    public final uga g;

    public qga(uga ugaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = ugaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        uga ugaVar = this.g;
        switch (b) {
            case 0:
                kga kgaVar = ugaVar.h;
                double atan2 = Math.atan2(kgaVar.c - kgaVar.j, kgaVar.b - kgaVar.i) + 3.141592653589793d;
                kga kgaVar2 = ugaVar.h;
                double d = kgaVar2.k / 5.5f;
                this.d = kgaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = ugaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                kga kgaVar3 = ugaVar.h;
                float f = kgaVar3.c;
                this.d = kgaVar3.b + kgaVar3.d;
                this.e = f;
                return;
            case 2:
                kga kgaVar4 = ugaVar.h;
                float min = Math.min(kgaVar4.d, kgaVar4.e);
                kga kgaVar5 = ugaVar.h;
                this.d = (0.95105654f * min) + kgaVar5.b;
                this.e = ((-0.309017f) * min) + kgaVar5.c;
                return;
            case 3:
                kga kgaVar6 = ugaVar.h;
                this.d = kgaVar6.b;
                this.e = kgaVar6.c - Math.abs(kgaVar6.e);
                return;
            case 4:
                kga kgaVar7 = ugaVar.h;
                float f2 = kgaVar7.i;
                float f3 = kgaVar7.j;
                kgaVar7.i = f2;
                kgaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                kga kgaVar8 = ugaVar.h;
                this.d = kgaVar8.b;
                this.e = kgaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        uga ugaVar = this.g;
        switch (b) {
            case 0:
                kga kgaVar = ugaVar.h;
                double atan2 = Math.atan2(kgaVar.c - kgaVar.j, kgaVar.b - kgaVar.i) + 1.5707963267948966d;
                kga kgaVar2 = ugaVar.h;
                kga kgaVar3 = ugaVar.h;
                float f3 = kgaVar3.b;
                float f4 = kgaVar3.c;
                ugaVar.getClass();
                kgaVar3.k = Math.min((n3i.a(kgaVar2.b, kgaVar2.c, kgaVar2.i, kgaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                kga kgaVar4 = ugaVar.h;
                float a = n3i.a(kgaVar4.b, kgaVar4.c, f, f2);
                kgaVar4.e = a;
                kgaVar4.d = a;
                return;
            case 2:
                kga kgaVar5 = ugaVar.h;
                float a2 = n3i.a(kgaVar5.b, kgaVar5.c, f, f2);
                kgaVar5.e = a2;
                kgaVar5.d = a2;
                kga kgaVar6 = ugaVar.h;
                kgaVar6.h = (float) ((((float) Math.atan2(kgaVar6.c - f2, f - kgaVar6.b)) - 0.3141592653589793d) + kgaVar6.h);
                a();
                return;
            case 3:
                kga kgaVar7 = ugaVar.h;
                kgaVar7.h = (float) ((((float) Math.atan2(kgaVar7.c - f2, f - kgaVar7.b)) - 1.5707963267948966d) + kgaVar7.h);
                while (i < ugaVar.m.size()) {
                    tga tgaVar = (tga) ugaVar.m.get(i);
                    if (tgaVar instanceof sga) {
                        tgaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                kga kgaVar8 = ugaVar.h;
                kgaVar8.i = f;
                kgaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = kgaVar8.c;
                float f6 = kgaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = kgaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - kgaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + kgaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = kgaVar8.b;
                float f12 = kgaVar8.d;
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
                kgaVar8.i = f;
                kgaVar8.j = f2;
                return;
        }
        while (i < ugaVar.m.size()) {
            tga tgaVar2 = (tga) ugaVar.m.get(i);
            if (tgaVar2 != this) {
                tgaVar2.a();
            }
            i++;
        }
        kga kgaVar9 = ugaVar.h;
        kgaVar9.b = f;
        kgaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public qga(uga ugaVar, byte b) {
        this.f = b;
        this.g = ugaVar;
    }
}
