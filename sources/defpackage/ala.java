package defpackage;
public final class ala extends dla {
    public final byte f;
    public final ela g;

    public ala(ela elaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = elaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        ela elaVar = this.g;
        switch (b) {
            case 0:
                uka ukaVar = elaVar.h;
                double atan2 = Math.atan2(ukaVar.c - ukaVar.j, ukaVar.b - ukaVar.i) + 3.141592653589793d;
                uka ukaVar2 = elaVar.h;
                double d = ukaVar2.k / 5.5f;
                this.d = ukaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = elaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                uka ukaVar3 = elaVar.h;
                float f = ukaVar3.c;
                this.d = ukaVar3.b + ukaVar3.d;
                this.e = f;
                return;
            case 2:
                uka ukaVar4 = elaVar.h;
                float min = Math.min(ukaVar4.d, ukaVar4.e);
                uka ukaVar5 = elaVar.h;
                this.d = (0.95105654f * min) + ukaVar5.b;
                this.e = ((-0.309017f) * min) + ukaVar5.c;
                return;
            case 3:
                uka ukaVar6 = elaVar.h;
                this.d = ukaVar6.b;
                this.e = ukaVar6.c - Math.abs(ukaVar6.e);
                return;
            case 4:
                uka ukaVar7 = elaVar.h;
                float f2 = ukaVar7.i;
                float f3 = ukaVar7.j;
                ukaVar7.i = f2;
                ukaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                uka ukaVar8 = elaVar.h;
                this.d = ukaVar8.b;
                this.e = ukaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        ela elaVar = this.g;
        switch (b) {
            case 0:
                uka ukaVar = elaVar.h;
                double atan2 = Math.atan2(ukaVar.c - ukaVar.j, ukaVar.b - ukaVar.i) + 1.5707963267948966d;
                uka ukaVar2 = elaVar.h;
                uka ukaVar3 = elaVar.h;
                float f3 = ukaVar3.b;
                float f4 = ukaVar3.c;
                elaVar.getClass();
                ukaVar3.k = Math.min((n2f.a(ukaVar2.b, ukaVar2.c, ukaVar2.i, ukaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                uka ukaVar4 = elaVar.h;
                float a = n2f.a(ukaVar4.b, ukaVar4.c, f, f2);
                ukaVar4.e = a;
                ukaVar4.d = a;
                return;
            case 2:
                uka ukaVar5 = elaVar.h;
                float a2 = n2f.a(ukaVar5.b, ukaVar5.c, f, f2);
                ukaVar5.e = a2;
                ukaVar5.d = a2;
                uka ukaVar6 = elaVar.h;
                ukaVar6.h = (float) ((((float) Math.atan2(ukaVar6.c - f2, f - ukaVar6.b)) - 0.3141592653589793d) + ukaVar6.h);
                a();
                return;
            case 3:
                uka ukaVar7 = elaVar.h;
                ukaVar7.h = (float) ((((float) Math.atan2(ukaVar7.c - f2, f - ukaVar7.b)) - 1.5707963267948966d) + ukaVar7.h);
                while (i < elaVar.m.size()) {
                    dla dlaVar = (dla) elaVar.m.get(i);
                    if (dlaVar instanceof cla) {
                        dlaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                uka ukaVar8 = elaVar.h;
                ukaVar8.i = f;
                ukaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = ukaVar8.c;
                float f6 = ukaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = ukaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - ukaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + ukaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = ukaVar8.b;
                float f12 = ukaVar8.d;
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
                ukaVar8.i = f;
                ukaVar8.j = f2;
                return;
        }
        while (i < elaVar.m.size()) {
            dla dlaVar2 = (dla) elaVar.m.get(i);
            if (dlaVar2 != this) {
                dlaVar2.a();
            }
            i++;
        }
        uka ukaVar9 = elaVar.h;
        ukaVar9.b = f;
        ukaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public ala(ela elaVar, byte b) {
        this.f = b;
        this.g = elaVar;
    }
}
