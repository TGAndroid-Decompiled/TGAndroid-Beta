package defpackage;
public final class hoa extends koa {
    public final byte f;
    public final loa g;

    public hoa(loa loaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = loaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        loa loaVar = this.g;
        switch (b) {
            case 0:
                coa coaVar = loaVar.h;
                double atan2 = Math.atan2(coaVar.c - coaVar.j, coaVar.b - coaVar.i) + 3.141592653589793d;
                coa coaVar2 = loaVar.h;
                double d = coaVar2.k / 5.5f;
                this.d = coaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = loaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                coa coaVar3 = loaVar.h;
                float f = coaVar3.c;
                this.d = coaVar3.b + coaVar3.d;
                this.e = f;
                return;
            case 2:
                coa coaVar4 = loaVar.h;
                float min = Math.min(coaVar4.d, coaVar4.e);
                coa coaVar5 = loaVar.h;
                this.d = (0.95105654f * min) + coaVar5.b;
                this.e = ((-0.309017f) * min) + coaVar5.c;
                return;
            case 3:
                coa coaVar6 = loaVar.h;
                this.d = coaVar6.b;
                this.e = coaVar6.c - Math.abs(coaVar6.e);
                return;
            case 4:
                coa coaVar7 = loaVar.h;
                float f2 = coaVar7.i;
                float f3 = coaVar7.j;
                coaVar7.i = f2;
                coaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                coa coaVar8 = loaVar.h;
                this.d = coaVar8.b;
                this.e = coaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        loa loaVar = this.g;
        switch (b) {
            case 0:
                coa coaVar = loaVar.h;
                double atan2 = Math.atan2(coaVar.c - coaVar.j, coaVar.b - coaVar.i) + 1.5707963267948966d;
                coa coaVar2 = loaVar.h;
                coa coaVar3 = loaVar.h;
                float f3 = coaVar3.b;
                float f4 = coaVar3.c;
                loaVar.getClass();
                coaVar3.k = Math.min((s7f.a(coaVar2.b, coaVar2.c, coaVar2.i, coaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                coa coaVar4 = loaVar.h;
                float a = s7f.a(coaVar4.b, coaVar4.c, f, f2);
                coaVar4.e = a;
                coaVar4.d = a;
                return;
            case 2:
                coa coaVar5 = loaVar.h;
                float a2 = s7f.a(coaVar5.b, coaVar5.c, f, f2);
                coaVar5.e = a2;
                coaVar5.d = a2;
                coa coaVar6 = loaVar.h;
                coaVar6.h = (float) ((((float) Math.atan2(coaVar6.c - f2, f - coaVar6.b)) - 0.3141592653589793d) + coaVar6.h);
                a();
                return;
            case 3:
                coa coaVar7 = loaVar.h;
                coaVar7.h = (float) ((((float) Math.atan2(coaVar7.c - f2, f - coaVar7.b)) - 1.5707963267948966d) + coaVar7.h);
                while (i < loaVar.m.size()) {
                    koa koaVar = (koa) loaVar.m.get(i);
                    if (koaVar instanceof joa) {
                        koaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                coa coaVar8 = loaVar.h;
                coaVar8.i = f;
                coaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = coaVar8.c;
                float f6 = coaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = coaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - coaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + coaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = coaVar8.b;
                float f12 = coaVar8.d;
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
                coaVar8.i = f;
                coaVar8.j = f2;
                return;
        }
        while (i < loaVar.m.size()) {
            koa koaVar2 = (koa) loaVar.m.get(i);
            if (koaVar2 != this) {
                koaVar2.a();
            }
            i++;
        }
        coa coaVar9 = loaVar.h;
        coaVar9.b = f;
        coaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public hoa(loa loaVar, byte b) {
        this.f = b;
        this.g = loaVar;
    }
}
