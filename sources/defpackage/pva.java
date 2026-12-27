package defpackage;
public final class pva extends sva {
    public final byte f;
    public final tva g;

    public pva(tva tvaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = tvaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        tva tvaVar = this.g;
        switch (b) {
            case 0:
                kva kvaVar = tvaVar.h;
                double atan2 = Math.atan2(kvaVar.c - kvaVar.j, kvaVar.b - kvaVar.i) + 3.141592653589793d;
                kva kvaVar2 = tvaVar.h;
                double d = kvaVar2.k / 5.5f;
                this.d = kvaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = tvaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                kva kvaVar3 = tvaVar.h;
                float f = kvaVar3.c;
                this.d = kvaVar3.b + kvaVar3.d;
                this.e = f;
                return;
            case 2:
                kva kvaVar4 = tvaVar.h;
                float min = Math.min(kvaVar4.d, kvaVar4.e);
                kva kvaVar5 = tvaVar.h;
                this.d = (0.95105654f * min) + kvaVar5.b;
                this.e = ((-0.309017f) * min) + kvaVar5.c;
                return;
            case 3:
                kva kvaVar6 = tvaVar.h;
                this.d = kvaVar6.b;
                this.e = kvaVar6.c - Math.abs(kvaVar6.e);
                return;
            case 4:
                kva kvaVar7 = tvaVar.h;
                float f2 = kvaVar7.i;
                float f3 = kvaVar7.j;
                kvaVar7.i = f2;
                kvaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                kva kvaVar8 = tvaVar.h;
                this.d = kvaVar8.b;
                this.e = kvaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        tva tvaVar = this.g;
        switch (b) {
            case 0:
                kva kvaVar = tvaVar.h;
                double atan2 = Math.atan2(kvaVar.c - kvaVar.j, kvaVar.b - kvaVar.i) + 1.5707963267948966d;
                kva kvaVar2 = tvaVar.h;
                kva kvaVar3 = tvaVar.h;
                float f3 = kvaVar3.b;
                float f4 = kvaVar3.c;
                tvaVar.getClass();
                kvaVar3.k = Math.min((w0h.a(kvaVar2.b, kvaVar2.c, kvaVar2.i, kvaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                kva kvaVar4 = tvaVar.h;
                float a = w0h.a(kvaVar4.b, kvaVar4.c, f, f2);
                kvaVar4.e = a;
                kvaVar4.d = a;
                return;
            case 2:
                kva kvaVar5 = tvaVar.h;
                float a2 = w0h.a(kvaVar5.b, kvaVar5.c, f, f2);
                kvaVar5.e = a2;
                kvaVar5.d = a2;
                kva kvaVar6 = tvaVar.h;
                kvaVar6.h = (float) ((((float) Math.atan2(kvaVar6.c - f2, f - kvaVar6.b)) - 0.3141592653589793d) + kvaVar6.h);
                a();
                return;
            case 3:
                kva kvaVar7 = tvaVar.h;
                kvaVar7.h = (float) ((((float) Math.atan2(kvaVar7.c - f2, f - kvaVar7.b)) - 1.5707963267948966d) + kvaVar7.h);
                while (i < tvaVar.m.size()) {
                    sva svaVar = (sva) tvaVar.m.get(i);
                    if (svaVar instanceof rva) {
                        svaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                kva kvaVar8 = tvaVar.h;
                kvaVar8.i = f;
                kvaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = kvaVar8.c;
                float f6 = kvaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = kvaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - kvaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + kvaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = kvaVar8.b;
                float f12 = kvaVar8.d;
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
                kvaVar8.i = f;
                kvaVar8.j = f2;
                return;
        }
        while (i < tvaVar.m.size()) {
            sva svaVar2 = (sva) tvaVar.m.get(i);
            if (svaVar2 != this) {
                svaVar2.a();
            }
            i++;
        }
        kva kvaVar9 = tvaVar.h;
        kvaVar9.b = f;
        kvaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public pva(tva tvaVar, byte b) {
        this.f = b;
        this.g = tvaVar;
    }
}
