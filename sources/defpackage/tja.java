package defpackage;
public final class tja extends wja {
    public final byte f;
    public final xja g;

    public tja(xja xjaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = xjaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        xja xjaVar = this.g;
        switch (b) {
            case 0:
                oja ojaVar = xjaVar.h;
                double atan2 = Math.atan2(ojaVar.c - ojaVar.j, ojaVar.b - ojaVar.i) + 3.141592653589793d;
                oja ojaVar2 = xjaVar.h;
                double d = ojaVar2.k / 5.5f;
                this.d = ojaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = xjaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                oja ojaVar3 = xjaVar.h;
                float f = ojaVar3.c;
                this.d = ojaVar3.b + ojaVar3.d;
                this.e = f;
                return;
            case 2:
                oja ojaVar4 = xjaVar.h;
                float min = Math.min(ojaVar4.d, ojaVar4.e);
                oja ojaVar5 = xjaVar.h;
                this.d = (0.95105654f * min) + ojaVar5.b;
                this.e = ((-0.309017f) * min) + ojaVar5.c;
                return;
            case 3:
                oja ojaVar6 = xjaVar.h;
                this.d = ojaVar6.b;
                this.e = ojaVar6.c - Math.abs(ojaVar6.e);
                return;
            case 4:
                oja ojaVar7 = xjaVar.h;
                float f2 = ojaVar7.i;
                float f3 = ojaVar7.j;
                ojaVar7.i = f2;
                ojaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                oja ojaVar8 = xjaVar.h;
                this.d = ojaVar8.b;
                this.e = ojaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        xja xjaVar = this.g;
        switch (b) {
            case 0:
                oja ojaVar = xjaVar.h;
                double atan2 = Math.atan2(ojaVar.c - ojaVar.j, ojaVar.b - ojaVar.i) + 1.5707963267948966d;
                oja ojaVar2 = xjaVar.h;
                oja ojaVar3 = xjaVar.h;
                float f3 = ojaVar3.b;
                float f4 = ojaVar3.c;
                xjaVar.getClass();
                ojaVar3.k = Math.min((o1f.a(ojaVar2.b, ojaVar2.c, ojaVar2.i, ojaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                oja ojaVar4 = xjaVar.h;
                float a = o1f.a(ojaVar4.b, ojaVar4.c, f, f2);
                ojaVar4.e = a;
                ojaVar4.d = a;
                return;
            case 2:
                oja ojaVar5 = xjaVar.h;
                float a2 = o1f.a(ojaVar5.b, ojaVar5.c, f, f2);
                ojaVar5.e = a2;
                ojaVar5.d = a2;
                oja ojaVar6 = xjaVar.h;
                ojaVar6.h = (float) ((((float) Math.atan2(ojaVar6.c - f2, f - ojaVar6.b)) - 0.3141592653589793d) + ojaVar6.h);
                a();
                return;
            case 3:
                oja ojaVar7 = xjaVar.h;
                ojaVar7.h = (float) ((((float) Math.atan2(ojaVar7.c - f2, f - ojaVar7.b)) - 1.5707963267948966d) + ojaVar7.h);
                while (i < xjaVar.m.size()) {
                    wja wjaVar = (wja) xjaVar.m.get(i);
                    if (wjaVar instanceof vja) {
                        wjaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                oja ojaVar8 = xjaVar.h;
                ojaVar8.i = f;
                ojaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = ojaVar8.c;
                float f6 = ojaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = ojaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - ojaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + ojaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = ojaVar8.b;
                float f12 = ojaVar8.d;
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
                ojaVar8.i = f;
                ojaVar8.j = f2;
                return;
        }
        while (i < xjaVar.m.size()) {
            wja wjaVar2 = (wja) xjaVar.m.get(i);
            if (wjaVar2 != this) {
                wjaVar2.a();
            }
            i++;
        }
        oja ojaVar9 = xjaVar.h;
        ojaVar9.b = f;
        ojaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public tja(xja xjaVar, byte b) {
        this.f = b;
        this.g = xjaVar;
    }
}
