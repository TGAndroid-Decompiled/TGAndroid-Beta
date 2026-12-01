package defpackage;
public final class sha extends vha {
    public final byte f;
    public final wha g;

    public sha(wha whaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = whaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        wha whaVar = this.g;
        switch (b) {
            case 0:
                nha nhaVar = whaVar.h;
                double atan2 = Math.atan2(nhaVar.c - nhaVar.j, nhaVar.b - nhaVar.i) + 3.141592653589793d;
                nha nhaVar2 = whaVar.h;
                double d = nhaVar2.k / 5.5f;
                this.d = nhaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = whaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                nha nhaVar3 = whaVar.h;
                float f = nhaVar3.c;
                this.d = nhaVar3.b + nhaVar3.d;
                this.e = f;
                return;
            case 2:
                nha nhaVar4 = whaVar.h;
                float min = Math.min(nhaVar4.d, nhaVar4.e);
                nha nhaVar5 = whaVar.h;
                this.d = (0.95105654f * min) + nhaVar5.b;
                this.e = ((-0.309017f) * min) + nhaVar5.c;
                return;
            case 3:
                nha nhaVar6 = whaVar.h;
                this.d = nhaVar6.b;
                this.e = nhaVar6.c - Math.abs(nhaVar6.e);
                return;
            case 4:
                nha nhaVar7 = whaVar.h;
                float f2 = nhaVar7.i;
                float f3 = nhaVar7.j;
                nhaVar7.i = f2;
                nhaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                nha nhaVar8 = whaVar.h;
                this.d = nhaVar8.b;
                this.e = nhaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        wha whaVar = this.g;
        switch (b) {
            case 0:
                nha nhaVar = whaVar.h;
                double atan2 = Math.atan2(nhaVar.c - nhaVar.j, nhaVar.b - nhaVar.i) + 1.5707963267948966d;
                nha nhaVar2 = whaVar.h;
                nha nhaVar3 = whaVar.h;
                float f3 = nhaVar3.b;
                float f4 = nhaVar3.c;
                whaVar.getClass();
                nhaVar3.k = Math.min((wye.a(nhaVar2.b, nhaVar2.c, nhaVar2.i, nhaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                nha nhaVar4 = whaVar.h;
                float a = wye.a(nhaVar4.b, nhaVar4.c, f, f2);
                nhaVar4.e = a;
                nhaVar4.d = a;
                return;
            case 2:
                nha nhaVar5 = whaVar.h;
                float a2 = wye.a(nhaVar5.b, nhaVar5.c, f, f2);
                nhaVar5.e = a2;
                nhaVar5.d = a2;
                nha nhaVar6 = whaVar.h;
                nhaVar6.h = (float) ((((float) Math.atan2(nhaVar6.c - f2, f - nhaVar6.b)) - 0.3141592653589793d) + nhaVar6.h);
                a();
                return;
            case 3:
                nha nhaVar7 = whaVar.h;
                nhaVar7.h = (float) ((((float) Math.atan2(nhaVar7.c - f2, f - nhaVar7.b)) - 1.5707963267948966d) + nhaVar7.h);
                while (i < whaVar.m.size()) {
                    vha vhaVar = (vha) whaVar.m.get(i);
                    if (vhaVar instanceof uha) {
                        vhaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                nha nhaVar8 = whaVar.h;
                nhaVar8.i = f;
                nhaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = nhaVar8.c;
                float f6 = nhaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = nhaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - nhaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + nhaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = nhaVar8.b;
                float f12 = nhaVar8.d;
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
                nhaVar8.i = f;
                nhaVar8.j = f2;
                return;
        }
        while (i < whaVar.m.size()) {
            vha vhaVar2 = (vha) whaVar.m.get(i);
            if (vhaVar2 != this) {
                vhaVar2.a();
            }
            i++;
        }
        nha nhaVar9 = whaVar.h;
        nhaVar9.b = f;
        nhaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public sha(wha whaVar, byte b) {
        this.f = b;
        this.g = whaVar;
    }
}
