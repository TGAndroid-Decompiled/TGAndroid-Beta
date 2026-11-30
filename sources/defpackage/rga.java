package defpackage;
public final class rga extends uga {
    public final byte f;
    public final vga g;

    public rga(vga vgaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = vgaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        vga vgaVar = this.g;
        switch (b) {
            case 0:
                mga mgaVar = vgaVar.h;
                double atan2 = Math.atan2(mgaVar.c - mgaVar.j, mgaVar.b - mgaVar.i) + 3.141592653589793d;
                mga mgaVar2 = vgaVar.h;
                double d = mgaVar2.k / 5.5f;
                this.d = mgaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = vgaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                mga mgaVar3 = vgaVar.h;
                float f = mgaVar3.c;
                this.d = mgaVar3.b + mgaVar3.d;
                this.e = f;
                return;
            case 2:
                mga mgaVar4 = vgaVar.h;
                float min = Math.min(mgaVar4.d, mgaVar4.e);
                mga mgaVar5 = vgaVar.h;
                this.d = (0.95105654f * min) + mgaVar5.b;
                this.e = ((-0.309017f) * min) + mgaVar5.c;
                return;
            case 3:
                mga mgaVar6 = vgaVar.h;
                this.d = mgaVar6.b;
                this.e = mgaVar6.c - Math.abs(mgaVar6.e);
                return;
            case 4:
                mga mgaVar7 = vgaVar.h;
                float f2 = mgaVar7.i;
                float f3 = mgaVar7.j;
                mgaVar7.i = f2;
                mgaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                mga mgaVar8 = vgaVar.h;
                this.d = mgaVar8.b;
                this.e = mgaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        vga vgaVar = this.g;
        switch (b) {
            case 0:
                mga mgaVar = vgaVar.h;
                double atan2 = Math.atan2(mgaVar.c - mgaVar.j, mgaVar.b - mgaVar.i) + 1.5707963267948966d;
                mga mgaVar2 = vgaVar.h;
                mga mgaVar3 = vgaVar.h;
                float f3 = mgaVar3.b;
                float f4 = mgaVar3.c;
                vgaVar.getClass();
                mgaVar3.k = Math.min((vxe.a(mgaVar2.b, mgaVar2.c, mgaVar2.i, mgaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                mga mgaVar4 = vgaVar.h;
                float a = vxe.a(mgaVar4.b, mgaVar4.c, f, f2);
                mgaVar4.e = a;
                mgaVar4.d = a;
                return;
            case 2:
                mga mgaVar5 = vgaVar.h;
                float a2 = vxe.a(mgaVar5.b, mgaVar5.c, f, f2);
                mgaVar5.e = a2;
                mgaVar5.d = a2;
                mga mgaVar6 = vgaVar.h;
                mgaVar6.h = (float) ((((float) Math.atan2(mgaVar6.c - f2, f - mgaVar6.b)) - 0.3141592653589793d) + mgaVar6.h);
                a();
                return;
            case 3:
                mga mgaVar7 = vgaVar.h;
                mgaVar7.h = (float) ((((float) Math.atan2(mgaVar7.c - f2, f - mgaVar7.b)) - 1.5707963267948966d) + mgaVar7.h);
                while (i < vgaVar.m.size()) {
                    uga ugaVar = (uga) vgaVar.m.get(i);
                    if (ugaVar instanceof tga) {
                        ugaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                mga mgaVar8 = vgaVar.h;
                mgaVar8.i = f;
                mgaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = mgaVar8.c;
                float f6 = mgaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = mgaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - mgaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + mgaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = mgaVar8.b;
                float f12 = mgaVar8.d;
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
                mgaVar8.i = f;
                mgaVar8.j = f2;
                return;
        }
        while (i < vgaVar.m.size()) {
            uga ugaVar2 = (uga) vgaVar.m.get(i);
            if (ugaVar2 != this) {
                ugaVar2.a();
            }
            i++;
        }
        mga mgaVar9 = vgaVar.h;
        mgaVar9.b = f;
        mgaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public rga(vga vgaVar, byte b) {
        this.f = b;
        this.g = vgaVar;
    }
}
