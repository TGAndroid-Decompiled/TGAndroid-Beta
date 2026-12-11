package defpackage;
public final class tka extends wka {
    public final byte f;
    public final xka g;

    public tka(xka xkaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = xkaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        xka xkaVar = this.g;
        switch (b) {
            case 0:
                oka okaVar = xkaVar.h;
                double atan2 = Math.atan2(okaVar.c - okaVar.j, okaVar.b - okaVar.i) + 3.141592653589793d;
                oka okaVar2 = xkaVar.h;
                double d = okaVar2.k / 5.5f;
                this.d = okaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = xkaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                oka okaVar3 = xkaVar.h;
                float f = okaVar3.c;
                this.d = okaVar3.b + okaVar3.d;
                this.e = f;
                return;
            case 2:
                oka okaVar4 = xkaVar.h;
                float min = Math.min(okaVar4.d, okaVar4.e);
                oka okaVar5 = xkaVar.h;
                this.d = (0.95105654f * min) + okaVar5.b;
                this.e = ((-0.309017f) * min) + okaVar5.c;
                return;
            case 3:
                oka okaVar6 = xkaVar.h;
                this.d = okaVar6.b;
                this.e = okaVar6.c - Math.abs(okaVar6.e);
                return;
            case 4:
                oka okaVar7 = xkaVar.h;
                float f2 = okaVar7.i;
                float f3 = okaVar7.j;
                okaVar7.i = f2;
                okaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                oka okaVar8 = xkaVar.h;
                this.d = okaVar8.b;
                this.e = okaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        xka xkaVar = this.g;
        switch (b) {
            case 0:
                oka okaVar = xkaVar.h;
                double atan2 = Math.atan2(okaVar.c - okaVar.j, okaVar.b - okaVar.i) + 1.5707963267948966d;
                oka okaVar2 = xkaVar.h;
                oka okaVar3 = xkaVar.h;
                float f3 = okaVar3.b;
                float f4 = okaVar3.c;
                xkaVar.getClass();
                okaVar3.k = Math.min((e2f.a(okaVar2.b, okaVar2.c, okaVar2.i, okaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                oka okaVar4 = xkaVar.h;
                float a = e2f.a(okaVar4.b, okaVar4.c, f, f2);
                okaVar4.e = a;
                okaVar4.d = a;
                return;
            case 2:
                oka okaVar5 = xkaVar.h;
                float a2 = e2f.a(okaVar5.b, okaVar5.c, f, f2);
                okaVar5.e = a2;
                okaVar5.d = a2;
                oka okaVar6 = xkaVar.h;
                okaVar6.h = (float) ((((float) Math.atan2(okaVar6.c - f2, f - okaVar6.b)) - 0.3141592653589793d) + okaVar6.h);
                a();
                return;
            case 3:
                oka okaVar7 = xkaVar.h;
                okaVar7.h = (float) ((((float) Math.atan2(okaVar7.c - f2, f - okaVar7.b)) - 1.5707963267948966d) + okaVar7.h);
                while (i < xkaVar.m.size()) {
                    wka wkaVar = (wka) xkaVar.m.get(i);
                    if (wkaVar instanceof vka) {
                        wkaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                oka okaVar8 = xkaVar.h;
                okaVar8.i = f;
                okaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = okaVar8.c;
                float f6 = okaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = okaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - okaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + okaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = okaVar8.b;
                float f12 = okaVar8.d;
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
                okaVar8.i = f;
                okaVar8.j = f2;
                return;
        }
        while (i < xkaVar.m.size()) {
            wka wkaVar2 = (wka) xkaVar.m.get(i);
            if (wkaVar2 != this) {
                wkaVar2.a();
            }
            i++;
        }
        oka okaVar9 = xkaVar.h;
        okaVar9.b = f;
        okaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public tka(xka xkaVar, byte b) {
        this.f = b;
        this.g = xkaVar;
    }
}
