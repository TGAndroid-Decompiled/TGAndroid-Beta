package defpackage;
public final class vha extends yha {
    public final byte f;
    public final zha g;

    public vha(zha zhaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = zhaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        zha zhaVar = this.g;
        switch (b) {
            case 0:
                qha qhaVar = zhaVar.h;
                double atan2 = Math.atan2(qhaVar.c - qhaVar.j, qhaVar.b - qhaVar.i) + 3.141592653589793d;
                qha qhaVar2 = zhaVar.h;
                double d = qhaVar2.k / 5.5f;
                this.d = qhaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = zhaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                qha qhaVar3 = zhaVar.h;
                float f = qhaVar3.c;
                this.d = qhaVar3.b + qhaVar3.d;
                this.e = f;
                return;
            case 2:
                qha qhaVar4 = zhaVar.h;
                float min = Math.min(qhaVar4.d, qhaVar4.e);
                qha qhaVar5 = zhaVar.h;
                this.d = (0.95105654f * min) + qhaVar5.b;
                this.e = ((-0.309017f) * min) + qhaVar5.c;
                return;
            case 3:
                qha qhaVar6 = zhaVar.h;
                this.d = qhaVar6.b;
                this.e = qhaVar6.c - Math.abs(qhaVar6.e);
                return;
            case 4:
                qha qhaVar7 = zhaVar.h;
                float f2 = qhaVar7.i;
                float f3 = qhaVar7.j;
                qhaVar7.i = f2;
                qhaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                qha qhaVar8 = zhaVar.h;
                this.d = qhaVar8.b;
                this.e = qhaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        zha zhaVar = this.g;
        switch (b) {
            case 0:
                qha qhaVar = zhaVar.h;
                double atan2 = Math.atan2(qhaVar.c - qhaVar.j, qhaVar.b - qhaVar.i) + 1.5707963267948966d;
                qha qhaVar2 = zhaVar.h;
                qha qhaVar3 = zhaVar.h;
                float f3 = qhaVar3.b;
                float f4 = qhaVar3.c;
                zhaVar.getClass();
                qhaVar3.k = Math.min((zye.a(qhaVar2.b, qhaVar2.c, qhaVar2.i, qhaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                qha qhaVar4 = zhaVar.h;
                float a = zye.a(qhaVar4.b, qhaVar4.c, f, f2);
                qhaVar4.e = a;
                qhaVar4.d = a;
                return;
            case 2:
                qha qhaVar5 = zhaVar.h;
                float a2 = zye.a(qhaVar5.b, qhaVar5.c, f, f2);
                qhaVar5.e = a2;
                qhaVar5.d = a2;
                qha qhaVar6 = zhaVar.h;
                qhaVar6.h = (float) ((((float) Math.atan2(qhaVar6.c - f2, f - qhaVar6.b)) - 0.3141592653589793d) + qhaVar6.h);
                a();
                return;
            case 3:
                qha qhaVar7 = zhaVar.h;
                qhaVar7.h = (float) ((((float) Math.atan2(qhaVar7.c - f2, f - qhaVar7.b)) - 1.5707963267948966d) + qhaVar7.h);
                while (i < zhaVar.m.size()) {
                    yha yhaVar = (yha) zhaVar.m.get(i);
                    if (yhaVar instanceof xha) {
                        yhaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                qha qhaVar8 = zhaVar.h;
                qhaVar8.i = f;
                qhaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = qhaVar8.c;
                float f6 = qhaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = qhaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - qhaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + qhaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = qhaVar8.b;
                float f12 = qhaVar8.d;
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
                qhaVar8.i = f;
                qhaVar8.j = f2;
                return;
        }
        while (i < zhaVar.m.size()) {
            yha yhaVar2 = (yha) zhaVar.m.get(i);
            if (yhaVar2 != this) {
                yhaVar2.a();
            }
            i++;
        }
        qha qhaVar9 = zhaVar.h;
        qhaVar9.b = f;
        qhaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public vha(zha zhaVar, byte b) {
        this.f = b;
        this.g = zhaVar;
    }
}
