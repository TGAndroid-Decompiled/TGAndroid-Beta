package defpackage;
public final class lfa extends ofa {
    public final byte f;
    public final pfa g;

    public lfa(pfa pfaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = pfaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        pfa pfaVar = this.g;
        switch (b) {
            case 0:
                gfa gfaVar = pfaVar.h;
                double atan2 = Math.atan2(gfaVar.c - gfaVar.j, gfaVar.b - gfaVar.i) + 3.141592653589793d;
                gfa gfaVar2 = pfaVar.h;
                double d = gfaVar2.k / 5.5f;
                this.d = gfaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = pfaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                gfa gfaVar3 = pfaVar.h;
                float f = gfaVar3.c;
                this.d = gfaVar3.b + gfaVar3.d;
                this.e = f;
                return;
            case 2:
                gfa gfaVar4 = pfaVar.h;
                float min = Math.min(gfaVar4.d, gfaVar4.e);
                gfa gfaVar5 = pfaVar.h;
                this.d = (0.95105654f * min) + gfaVar5.b;
                this.e = ((-0.309017f) * min) + gfaVar5.c;
                return;
            case 3:
                gfa gfaVar6 = pfaVar.h;
                this.d = gfaVar6.b;
                this.e = gfaVar6.c - Math.abs(gfaVar6.e);
                return;
            case 4:
                gfa gfaVar7 = pfaVar.h;
                float f2 = gfaVar7.i;
                float f3 = gfaVar7.j;
                gfaVar7.i = f2;
                gfaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                gfa gfaVar8 = pfaVar.h;
                this.d = gfaVar8.b;
                this.e = gfaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        pfa pfaVar = this.g;
        switch (b) {
            case 0:
                gfa gfaVar = pfaVar.h;
                double atan2 = Math.atan2(gfaVar.c - gfaVar.j, gfaVar.b - gfaVar.i) + 1.5707963267948966d;
                gfa gfaVar2 = pfaVar.h;
                gfa gfaVar3 = pfaVar.h;
                float f3 = gfaVar3.b;
                float f4 = gfaVar3.c;
                pfaVar.getClass();
                gfaVar3.k = Math.min((awe.a(gfaVar2.b, gfaVar2.c, gfaVar2.i, gfaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                gfa gfaVar4 = pfaVar.h;
                float a = awe.a(gfaVar4.b, gfaVar4.c, f, f2);
                gfaVar4.e = a;
                gfaVar4.d = a;
                return;
            case 2:
                gfa gfaVar5 = pfaVar.h;
                float a2 = awe.a(gfaVar5.b, gfaVar5.c, f, f2);
                gfaVar5.e = a2;
                gfaVar5.d = a2;
                gfa gfaVar6 = pfaVar.h;
                gfaVar6.h = (float) ((((float) Math.atan2(gfaVar6.c - f2, f - gfaVar6.b)) - 0.3141592653589793d) + gfaVar6.h);
                a();
                return;
            case 3:
                gfa gfaVar7 = pfaVar.h;
                gfaVar7.h = (float) ((((float) Math.atan2(gfaVar7.c - f2, f - gfaVar7.b)) - 1.5707963267948966d) + gfaVar7.h);
                while (i < pfaVar.m.size()) {
                    ofa ofaVar = (ofa) pfaVar.m.get(i);
                    if (ofaVar instanceof nfa) {
                        ofaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                gfa gfaVar8 = pfaVar.h;
                gfaVar8.i = f;
                gfaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = gfaVar8.c;
                float f6 = gfaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = gfaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - gfaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + gfaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = gfaVar8.b;
                float f12 = gfaVar8.d;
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
                gfaVar8.i = f;
                gfaVar8.j = f2;
                return;
        }
        while (i < pfaVar.m.size()) {
            ofa ofaVar2 = (ofa) pfaVar.m.get(i);
            if (ofaVar2 != this) {
                ofaVar2.a();
            }
            i++;
        }
        gfa gfaVar9 = pfaVar.h;
        gfaVar9.b = f;
        gfaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public lfa(pfa pfaVar, byte b) {
        this.f = b;
        this.g = pfaVar;
    }
}
