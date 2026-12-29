package defpackage;
public final class bna extends ena {
    public final byte f;
    public final fna g;

    public bna(fna fnaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = fnaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        fna fnaVar = this.g;
        switch (b) {
            case 0:
                vma vmaVar = fnaVar.h;
                double atan2 = Math.atan2(vmaVar.c - vmaVar.j, vmaVar.b - vmaVar.i) + 3.141592653589793d;
                vma vmaVar2 = fnaVar.h;
                double d = vmaVar2.k / 5.5f;
                this.d = vmaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = fnaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                vma vmaVar3 = fnaVar.h;
                float f = vmaVar3.c;
                this.d = vmaVar3.b + vmaVar3.d;
                this.e = f;
                return;
            case 2:
                vma vmaVar4 = fnaVar.h;
                float min = Math.min(vmaVar4.d, vmaVar4.e);
                vma vmaVar5 = fnaVar.h;
                this.d = (0.95105654f * min) + vmaVar5.b;
                this.e = ((-0.309017f) * min) + vmaVar5.c;
                return;
            case 3:
                vma vmaVar6 = fnaVar.h;
                this.d = vmaVar6.b;
                this.e = vmaVar6.c - Math.abs(vmaVar6.e);
                return;
            case 4:
                vma vmaVar7 = fnaVar.h;
                float f2 = vmaVar7.i;
                float f3 = vmaVar7.j;
                vmaVar7.i = f2;
                vmaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                vma vmaVar8 = fnaVar.h;
                this.d = vmaVar8.b;
                this.e = vmaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        fna fnaVar = this.g;
        switch (b) {
            case 0:
                vma vmaVar = fnaVar.h;
                double atan2 = Math.atan2(vmaVar.c - vmaVar.j, vmaVar.b - vmaVar.i) + 1.5707963267948966d;
                vma vmaVar2 = fnaVar.h;
                vma vmaVar3 = fnaVar.h;
                float f3 = vmaVar3.b;
                float f4 = vmaVar3.c;
                fnaVar.getClass();
                vmaVar3.k = Math.min((lvh.a(vmaVar2.b, vmaVar2.c, vmaVar2.i, vmaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                vma vmaVar4 = fnaVar.h;
                float a = lvh.a(vmaVar4.b, vmaVar4.c, f, f2);
                vmaVar4.e = a;
                vmaVar4.d = a;
                return;
            case 2:
                vma vmaVar5 = fnaVar.h;
                float a2 = lvh.a(vmaVar5.b, vmaVar5.c, f, f2);
                vmaVar5.e = a2;
                vmaVar5.d = a2;
                vma vmaVar6 = fnaVar.h;
                vmaVar6.h = (float) ((((float) Math.atan2(vmaVar6.c - f2, f - vmaVar6.b)) - 0.3141592653589793d) + vmaVar6.h);
                a();
                return;
            case 3:
                vma vmaVar7 = fnaVar.h;
                vmaVar7.h = (float) ((((float) Math.atan2(vmaVar7.c - f2, f - vmaVar7.b)) - 1.5707963267948966d) + vmaVar7.h);
                while (i < fnaVar.m.size()) {
                    ena enaVar = (ena) fnaVar.m.get(i);
                    if (enaVar instanceof dna) {
                        enaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                vma vmaVar8 = fnaVar.h;
                vmaVar8.i = f;
                vmaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = vmaVar8.c;
                float f6 = vmaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = vmaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - vmaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + vmaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = vmaVar8.b;
                float f12 = vmaVar8.d;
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
                vmaVar8.i = f;
                vmaVar8.j = f2;
                return;
        }
        while (i < fnaVar.m.size()) {
            ena enaVar2 = (ena) fnaVar.m.get(i);
            if (enaVar2 != this) {
                enaVar2.a();
            }
            i++;
        }
        vma vmaVar9 = fnaVar.h;
        vmaVar9.b = f;
        vmaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public bna(fna fnaVar, byte b) {
        this.f = b;
        this.g = fnaVar;
    }
}
