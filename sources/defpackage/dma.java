package defpackage;
public final class dma extends gma {
    public final byte f;
    public final hma g;

    public dma(hma hmaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = hmaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        hma hmaVar = this.g;
        switch (b) {
            case 0:
                yla ylaVar = hmaVar.h;
                double atan2 = Math.atan2(ylaVar.c - ylaVar.j, ylaVar.b - ylaVar.i) + 3.141592653589793d;
                yla ylaVar2 = hmaVar.h;
                double d = ylaVar2.k / 5.5f;
                this.d = ylaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = hmaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                yla ylaVar3 = hmaVar.h;
                float f = ylaVar3.c;
                this.d = ylaVar3.b + ylaVar3.d;
                this.e = f;
                return;
            case 2:
                yla ylaVar4 = hmaVar.h;
                float min = Math.min(ylaVar4.d, ylaVar4.e);
                yla ylaVar5 = hmaVar.h;
                this.d = (0.95105654f * min) + ylaVar5.b;
                this.e = ((-0.309017f) * min) + ylaVar5.c;
                return;
            case 3:
                yla ylaVar6 = hmaVar.h;
                this.d = ylaVar6.b;
                this.e = ylaVar6.c - Math.abs(ylaVar6.e);
                return;
            case 4:
                yla ylaVar7 = hmaVar.h;
                float f2 = ylaVar7.i;
                float f3 = ylaVar7.j;
                ylaVar7.i = f2;
                ylaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                yla ylaVar8 = hmaVar.h;
                this.d = ylaVar8.b;
                this.e = ylaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        hma hmaVar = this.g;
        switch (b) {
            case 0:
                yla ylaVar = hmaVar.h;
                double atan2 = Math.atan2(ylaVar.c - ylaVar.j, ylaVar.b - ylaVar.i) + 1.5707963267948966d;
                yla ylaVar2 = hmaVar.h;
                yla ylaVar3 = hmaVar.h;
                float f3 = ylaVar3.b;
                float f4 = ylaVar3.c;
                hmaVar.getClass();
                ylaVar3.k = Math.min((b4f.a(ylaVar2.b, ylaVar2.c, ylaVar2.i, ylaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                yla ylaVar4 = hmaVar.h;
                float a = b4f.a(ylaVar4.b, ylaVar4.c, f, f2);
                ylaVar4.e = a;
                ylaVar4.d = a;
                return;
            case 2:
                yla ylaVar5 = hmaVar.h;
                float a2 = b4f.a(ylaVar5.b, ylaVar5.c, f, f2);
                ylaVar5.e = a2;
                ylaVar5.d = a2;
                yla ylaVar6 = hmaVar.h;
                ylaVar6.h = (float) ((((float) Math.atan2(ylaVar6.c - f2, f - ylaVar6.b)) - 0.3141592653589793d) + ylaVar6.h);
                a();
                return;
            case 3:
                yla ylaVar7 = hmaVar.h;
                ylaVar7.h = (float) ((((float) Math.atan2(ylaVar7.c - f2, f - ylaVar7.b)) - 1.5707963267948966d) + ylaVar7.h);
                while (i < hmaVar.m.size()) {
                    gma gmaVar = (gma) hmaVar.m.get(i);
                    if (gmaVar instanceof fma) {
                        gmaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                yla ylaVar8 = hmaVar.h;
                ylaVar8.i = f;
                ylaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = ylaVar8.c;
                float f6 = ylaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = ylaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - ylaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + ylaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = ylaVar8.b;
                float f12 = ylaVar8.d;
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
                ylaVar8.i = f;
                ylaVar8.j = f2;
                return;
        }
        while (i < hmaVar.m.size()) {
            gma gmaVar2 = (gma) hmaVar.m.get(i);
            if (gmaVar2 != this) {
                gmaVar2.a();
            }
            i++;
        }
        yla ylaVar9 = hmaVar.h;
        ylaVar9.b = f;
        ylaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public dma(hma hmaVar, byte b) {
        this.f = b;
        this.g = hmaVar;
    }
}
