package defpackage;
public final class gma extends jma {
    public final byte f;
    public final kma g;

    public gma(kma kmaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = kmaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        kma kmaVar = this.g;
        switch (b) {
            case 0:
                bma bmaVar = kmaVar.h;
                double atan2 = Math.atan2(bmaVar.c - bmaVar.j, bmaVar.b - bmaVar.i) + 3.141592653589793d;
                bma bmaVar2 = kmaVar.h;
                double d = bmaVar2.k / 5.5f;
                this.d = bmaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = kmaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                bma bmaVar3 = kmaVar.h;
                float f = bmaVar3.c;
                this.d = bmaVar3.b + bmaVar3.d;
                this.e = f;
                return;
            case 2:
                bma bmaVar4 = kmaVar.h;
                float min = Math.min(bmaVar4.d, bmaVar4.e);
                bma bmaVar5 = kmaVar.h;
                this.d = (0.95105654f * min) + bmaVar5.b;
                this.e = ((-0.309017f) * min) + bmaVar5.c;
                return;
            case 3:
                bma bmaVar6 = kmaVar.h;
                this.d = bmaVar6.b;
                this.e = bmaVar6.c - Math.abs(bmaVar6.e);
                return;
            case 4:
                bma bmaVar7 = kmaVar.h;
                float f2 = bmaVar7.i;
                float f3 = bmaVar7.j;
                bmaVar7.i = f2;
                bmaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                bma bmaVar8 = kmaVar.h;
                this.d = bmaVar8.b;
                this.e = bmaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        kma kmaVar = this.g;
        switch (b) {
            case 0:
                bma bmaVar = kmaVar.h;
                double atan2 = Math.atan2(bmaVar.c - bmaVar.j, bmaVar.b - bmaVar.i) + 1.5707963267948966d;
                bma bmaVar2 = kmaVar.h;
                bma bmaVar3 = kmaVar.h;
                float f3 = bmaVar3.b;
                float f4 = bmaVar3.c;
                kmaVar.getClass();
                bmaVar3.k = Math.min((l4f.a(bmaVar2.b, bmaVar2.c, bmaVar2.i, bmaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                bma bmaVar4 = kmaVar.h;
                float a = l4f.a(bmaVar4.b, bmaVar4.c, f, f2);
                bmaVar4.e = a;
                bmaVar4.d = a;
                return;
            case 2:
                bma bmaVar5 = kmaVar.h;
                float a2 = l4f.a(bmaVar5.b, bmaVar5.c, f, f2);
                bmaVar5.e = a2;
                bmaVar5.d = a2;
                bma bmaVar6 = kmaVar.h;
                bmaVar6.h = (float) ((((float) Math.atan2(bmaVar6.c - f2, f - bmaVar6.b)) - 0.3141592653589793d) + bmaVar6.h);
                a();
                return;
            case 3:
                bma bmaVar7 = kmaVar.h;
                bmaVar7.h = (float) ((((float) Math.atan2(bmaVar7.c - f2, f - bmaVar7.b)) - 1.5707963267948966d) + bmaVar7.h);
                while (i < kmaVar.m.size()) {
                    jma jmaVar = (jma) kmaVar.m.get(i);
                    if (jmaVar instanceof ima) {
                        jmaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                bma bmaVar8 = kmaVar.h;
                bmaVar8.i = f;
                bmaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = bmaVar8.c;
                float f6 = bmaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = bmaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - bmaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + bmaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = bmaVar8.b;
                float f12 = bmaVar8.d;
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
                bmaVar8.i = f;
                bmaVar8.j = f2;
                return;
        }
        while (i < kmaVar.m.size()) {
            jma jmaVar2 = (jma) kmaVar.m.get(i);
            if (jmaVar2 != this) {
                jmaVar2.a();
            }
            i++;
        }
        bma bmaVar9 = kmaVar.h;
        bmaVar9.b = f;
        bmaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public gma(kma kmaVar, byte b) {
        this.f = b;
        this.g = kmaVar;
    }
}
