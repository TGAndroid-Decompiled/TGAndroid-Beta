package defpackage;
public final class lia extends oia {
    public final byte f;
    public final pia g;

    public lia(pia piaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = piaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        pia piaVar = this.g;
        switch (b) {
            case 0:
                gia giaVar = piaVar.h;
                double atan2 = Math.atan2(giaVar.c - giaVar.j, giaVar.b - giaVar.i) + 3.141592653589793d;
                gia giaVar2 = piaVar.h;
                double d = giaVar2.k / 5.5f;
                this.d = giaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = piaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                gia giaVar3 = piaVar.h;
                float f = giaVar3.c;
                this.d = giaVar3.b + giaVar3.d;
                this.e = f;
                return;
            case 2:
                gia giaVar4 = piaVar.h;
                float min = Math.min(giaVar4.d, giaVar4.e);
                gia giaVar5 = piaVar.h;
                this.d = (0.95105654f * min) + giaVar5.b;
                this.e = ((-0.309017f) * min) + giaVar5.c;
                return;
            case 3:
                gia giaVar6 = piaVar.h;
                this.d = giaVar6.b;
                this.e = giaVar6.c - Math.abs(giaVar6.e);
                return;
            case 4:
                gia giaVar7 = piaVar.h;
                float f2 = giaVar7.i;
                float f3 = giaVar7.j;
                giaVar7.i = f2;
                giaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                gia giaVar8 = piaVar.h;
                this.d = giaVar8.b;
                this.e = giaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        pia piaVar = this.g;
        switch (b) {
            case 0:
                gia giaVar = piaVar.h;
                double atan2 = Math.atan2(giaVar.c - giaVar.j, giaVar.b - giaVar.i) + 1.5707963267948966d;
                gia giaVar2 = piaVar.h;
                gia giaVar3 = piaVar.h;
                float f3 = giaVar3.b;
                float f4 = giaVar3.c;
                piaVar.getClass();
                giaVar3.k = Math.min((xze.a(giaVar2.b, giaVar2.c, giaVar2.i, giaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                gia giaVar4 = piaVar.h;
                float a = xze.a(giaVar4.b, giaVar4.c, f, f2);
                giaVar4.e = a;
                giaVar4.d = a;
                return;
            case 2:
                gia giaVar5 = piaVar.h;
                float a2 = xze.a(giaVar5.b, giaVar5.c, f, f2);
                giaVar5.e = a2;
                giaVar5.d = a2;
                gia giaVar6 = piaVar.h;
                giaVar6.h = (float) ((((float) Math.atan2(giaVar6.c - f2, f - giaVar6.b)) - 0.3141592653589793d) + giaVar6.h);
                a();
                return;
            case 3:
                gia giaVar7 = piaVar.h;
                giaVar7.h = (float) ((((float) Math.atan2(giaVar7.c - f2, f - giaVar7.b)) - 1.5707963267948966d) + giaVar7.h);
                while (i < piaVar.m.size()) {
                    oia oiaVar = (oia) piaVar.m.get(i);
                    if (oiaVar instanceof nia) {
                        oiaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                gia giaVar8 = piaVar.h;
                giaVar8.i = f;
                giaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = giaVar8.c;
                float f6 = giaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = giaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - giaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + giaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = giaVar8.b;
                float f12 = giaVar8.d;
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
                giaVar8.i = f;
                giaVar8.j = f2;
                return;
        }
        while (i < piaVar.m.size()) {
            oia oiaVar2 = (oia) piaVar.m.get(i);
            if (oiaVar2 != this) {
                oiaVar2.a();
            }
            i++;
        }
        gia giaVar9 = piaVar.h;
        giaVar9.b = f;
        giaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public lia(pia piaVar, byte b) {
        this.f = b;
        this.g = piaVar;
    }
}
