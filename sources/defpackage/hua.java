package defpackage;
public final class hua extends kua {
    public final byte f;
    public final lua g;

    public hua(lua luaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = luaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        lua luaVar = this.g;
        switch (b) {
            case 0:
                cua cuaVar = luaVar.h;
                double atan2 = Math.atan2(cuaVar.c - cuaVar.j, cuaVar.b - cuaVar.i) + 3.141592653589793d;
                cua cuaVar2 = luaVar.h;
                double d = cuaVar2.k / 5.5f;
                this.d = cuaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = luaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                cua cuaVar3 = luaVar.h;
                float f = cuaVar3.c;
                this.d = cuaVar3.b + cuaVar3.d;
                this.e = f;
                return;
            case 2:
                cua cuaVar4 = luaVar.h;
                float min = Math.min(cuaVar4.d, cuaVar4.e);
                cua cuaVar5 = luaVar.h;
                this.d = (0.95105654f * min) + cuaVar5.b;
                this.e = ((-0.309017f) * min) + cuaVar5.c;
                return;
            case 3:
                cua cuaVar6 = luaVar.h;
                this.d = cuaVar6.b;
                this.e = cuaVar6.c - Math.abs(cuaVar6.e);
                return;
            case 4:
                cua cuaVar7 = luaVar.h;
                float f2 = cuaVar7.i;
                float f3 = cuaVar7.j;
                cuaVar7.i = f2;
                cuaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                cua cuaVar8 = luaVar.h;
                this.d = cuaVar8.b;
                this.e = cuaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        lua luaVar = this.g;
        switch (b) {
            case 0:
                cua cuaVar = luaVar.h;
                double atan2 = Math.atan2(cuaVar.c - cuaVar.j, cuaVar.b - cuaVar.i) + 1.5707963267948966d;
                cua cuaVar2 = luaVar.h;
                cua cuaVar3 = luaVar.h;
                float f3 = cuaVar3.b;
                float f4 = cuaVar3.c;
                luaVar.getClass();
                cuaVar3.k = Math.min((cff.a(cuaVar2.b, cuaVar2.c, cuaVar2.i, cuaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                cua cuaVar4 = luaVar.h;
                float a = cff.a(cuaVar4.b, cuaVar4.c, f, f2);
                cuaVar4.e = a;
                cuaVar4.d = a;
                return;
            case 2:
                cua cuaVar5 = luaVar.h;
                float a2 = cff.a(cuaVar5.b, cuaVar5.c, f, f2);
                cuaVar5.e = a2;
                cuaVar5.d = a2;
                cua cuaVar6 = luaVar.h;
                cuaVar6.h = (float) ((((float) Math.atan2(cuaVar6.c - f2, f - cuaVar6.b)) - 0.3141592653589793d) + cuaVar6.h);
                a();
                return;
            case 3:
                cua cuaVar7 = luaVar.h;
                cuaVar7.h = (float) ((((float) Math.atan2(cuaVar7.c - f2, f - cuaVar7.b)) - 1.5707963267948966d) + cuaVar7.h);
                while (i < luaVar.m.size()) {
                    kua kuaVar = (kua) luaVar.m.get(i);
                    if (kuaVar instanceof jua) {
                        kuaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                cua cuaVar8 = luaVar.h;
                cuaVar8.i = f;
                cuaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = cuaVar8.c;
                float f6 = cuaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = cuaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - cuaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + cuaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = cuaVar8.b;
                float f12 = cuaVar8.d;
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
                cuaVar8.i = f;
                cuaVar8.j = f2;
                return;
        }
        while (i < luaVar.m.size()) {
            kua kuaVar2 = (kua) luaVar.m.get(i);
            if (kuaVar2 != this) {
                kuaVar2.a();
            }
            i++;
        }
        cua cuaVar9 = luaVar.h;
        cuaVar9.b = f;
        cuaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public hua(lua luaVar, byte b) {
        this.f = b;
        this.g = luaVar;
    }
}
