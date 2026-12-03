package defpackage;
public final class mia extends pia {
    public final byte f;
    public final qia g;

    public mia(qia qiaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = qiaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        qia qiaVar = this.g;
        switch (b) {
            case 0:
                hia hiaVar = qiaVar.h;
                double atan2 = Math.atan2(hiaVar.c - hiaVar.j, hiaVar.b - hiaVar.i) + 3.141592653589793d;
                hia hiaVar2 = qiaVar.h;
                double d = hiaVar2.k / 5.5f;
                this.d = hiaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = qiaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                hia hiaVar3 = qiaVar.h;
                float f = hiaVar3.c;
                this.d = hiaVar3.b + hiaVar3.d;
                this.e = f;
                return;
            case 2:
                hia hiaVar4 = qiaVar.h;
                float min = Math.min(hiaVar4.d, hiaVar4.e);
                hia hiaVar5 = qiaVar.h;
                this.d = (0.95105654f * min) + hiaVar5.b;
                this.e = ((-0.309017f) * min) + hiaVar5.c;
                return;
            case 3:
                hia hiaVar6 = qiaVar.h;
                this.d = hiaVar6.b;
                this.e = hiaVar6.c - Math.abs(hiaVar6.e);
                return;
            case 4:
                hia hiaVar7 = qiaVar.h;
                float f2 = hiaVar7.i;
                float f3 = hiaVar7.j;
                hiaVar7.i = f2;
                hiaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                hia hiaVar8 = qiaVar.h;
                this.d = hiaVar8.b;
                this.e = hiaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        qia qiaVar = this.g;
        switch (b) {
            case 0:
                hia hiaVar = qiaVar.h;
                double atan2 = Math.atan2(hiaVar.c - hiaVar.j, hiaVar.b - hiaVar.i) + 1.5707963267948966d;
                hia hiaVar2 = qiaVar.h;
                hia hiaVar3 = qiaVar.h;
                float f3 = hiaVar3.b;
                float f4 = hiaVar3.c;
                qiaVar.getClass();
                hiaVar3.k = Math.min((xze.a(hiaVar2.b, hiaVar2.c, hiaVar2.i, hiaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                hia hiaVar4 = qiaVar.h;
                float a = xze.a(hiaVar4.b, hiaVar4.c, f, f2);
                hiaVar4.e = a;
                hiaVar4.d = a;
                return;
            case 2:
                hia hiaVar5 = qiaVar.h;
                float a2 = xze.a(hiaVar5.b, hiaVar5.c, f, f2);
                hiaVar5.e = a2;
                hiaVar5.d = a2;
                hia hiaVar6 = qiaVar.h;
                hiaVar6.h = (float) ((((float) Math.atan2(hiaVar6.c - f2, f - hiaVar6.b)) - 0.3141592653589793d) + hiaVar6.h);
                a();
                return;
            case 3:
                hia hiaVar7 = qiaVar.h;
                hiaVar7.h = (float) ((((float) Math.atan2(hiaVar7.c - f2, f - hiaVar7.b)) - 1.5707963267948966d) + hiaVar7.h);
                while (i < qiaVar.m.size()) {
                    pia piaVar = (pia) qiaVar.m.get(i);
                    if (piaVar instanceof oia) {
                        piaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                hia hiaVar8 = qiaVar.h;
                hiaVar8.i = f;
                hiaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = hiaVar8.c;
                float f6 = hiaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = hiaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - hiaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + hiaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = hiaVar8.b;
                float f12 = hiaVar8.d;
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
                hiaVar8.i = f;
                hiaVar8.j = f2;
                return;
        }
        while (i < qiaVar.m.size()) {
            pia piaVar2 = (pia) qiaVar.m.get(i);
            if (piaVar2 != this) {
                piaVar2.a();
            }
            i++;
        }
        hia hiaVar9 = qiaVar.h;
        hiaVar9.b = f;
        hiaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public mia(qia qiaVar, byte b) {
        this.f = b;
        this.g = qiaVar;
    }
}
