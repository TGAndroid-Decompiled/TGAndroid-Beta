package defpackage;
public final class fla extends ila {
    public final byte f;
    public final jla g;

    public fla(jla jlaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = jlaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        jla jlaVar = this.g;
        switch (b) {
            case 0:
                ala alaVar = jlaVar.h;
                double atan2 = Math.atan2(alaVar.c - alaVar.j, alaVar.b - alaVar.i) + 3.141592653589793d;
                ala alaVar2 = jlaVar.h;
                double d = alaVar2.k / 5.5f;
                this.d = alaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = jlaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                ala alaVar3 = jlaVar.h;
                float f = alaVar3.c;
                this.d = alaVar3.b + alaVar3.d;
                this.e = f;
                return;
            case 2:
                ala alaVar4 = jlaVar.h;
                float min = Math.min(alaVar4.d, alaVar4.e);
                ala alaVar5 = jlaVar.h;
                this.d = (0.95105654f * min) + alaVar5.b;
                this.e = ((-0.309017f) * min) + alaVar5.c;
                return;
            case 3:
                ala alaVar6 = jlaVar.h;
                this.d = alaVar6.b;
                this.e = alaVar6.c - Math.abs(alaVar6.e);
                return;
            case 4:
                ala alaVar7 = jlaVar.h;
                float f2 = alaVar7.i;
                float f3 = alaVar7.j;
                alaVar7.i = f2;
                alaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                ala alaVar8 = jlaVar.h;
                this.d = alaVar8.b;
                this.e = alaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        jla jlaVar = this.g;
        switch (b) {
            case 0:
                ala alaVar = jlaVar.h;
                double atan2 = Math.atan2(alaVar.c - alaVar.j, alaVar.b - alaVar.i) + 1.5707963267948966d;
                ala alaVar2 = jlaVar.h;
                ala alaVar3 = jlaVar.h;
                float f3 = alaVar3.b;
                float f4 = alaVar3.c;
                jlaVar.getClass();
                alaVar3.k = Math.min((srh.a(alaVar2.b, alaVar2.c, alaVar2.i, alaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                ala alaVar4 = jlaVar.h;
                float a = srh.a(alaVar4.b, alaVar4.c, f, f2);
                alaVar4.e = a;
                alaVar4.d = a;
                return;
            case 2:
                ala alaVar5 = jlaVar.h;
                float a2 = srh.a(alaVar5.b, alaVar5.c, f, f2);
                alaVar5.e = a2;
                alaVar5.d = a2;
                ala alaVar6 = jlaVar.h;
                alaVar6.h = (float) ((((float) Math.atan2(alaVar6.c - f2, f - alaVar6.b)) - 0.3141592653589793d) + alaVar6.h);
                a();
                return;
            case 3:
                ala alaVar7 = jlaVar.h;
                alaVar7.h = (float) ((((float) Math.atan2(alaVar7.c - f2, f - alaVar7.b)) - 1.5707963267948966d) + alaVar7.h);
                while (i < jlaVar.m.size()) {
                    ila ilaVar = (ila) jlaVar.m.get(i);
                    if (ilaVar instanceof hla) {
                        ilaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                ala alaVar8 = jlaVar.h;
                alaVar8.i = f;
                alaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = alaVar8.c;
                float f6 = alaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = alaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - alaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + alaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = alaVar8.b;
                float f12 = alaVar8.d;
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
                alaVar8.i = f;
                alaVar8.j = f2;
                return;
        }
        while (i < jlaVar.m.size()) {
            ila ilaVar2 = (ila) jlaVar.m.get(i);
            if (ilaVar2 != this) {
                ilaVar2.a();
            }
            i++;
        }
        ala alaVar9 = jlaVar.h;
        alaVar9.b = f;
        alaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public fla(jla jlaVar, byte b) {
        this.f = b;
        this.g = jlaVar;
    }
}
