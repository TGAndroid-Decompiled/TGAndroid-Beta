package defpackage;
public final class jua extends kua {
    public final cua f;
    public final float g;
    public final float h;
    public final lua i;

    public jua(lua luaVar, cua cuaVar, boolean z, boolean z2) {
        float f;
        this.i = luaVar;
        this.b = false;
        this.f = cuaVar;
        if (z) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        this.g = f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override
    public final void a() {
        cua cuaVar = this.f;
        if (cuaVar != null) {
            float f = (this.g * cuaVar.d) + cuaVar.b;
            float f2 = cuaVar.c;
            lua luaVar = this.i;
            luaVar.c(f, (this.h * cuaVar.e) + f2, true);
            float[] fArr = luaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        cua cuaVar = this.f;
        float f3 = ((-this.g) * cuaVar.d) + cuaVar.b;
        float f4 = ((-this.h) * cuaVar.e) + cuaVar.c;
        lua luaVar = this.i;
        luaVar.c(f, f2, false);
        luaVar.c(f3, f4, true);
        float[] fArr = luaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - cuaVar.h;
        cuaVar.d = ((float) Math.abs(Math.cos(atan2) * cff.a(f, f2, f5, f6))) / 2.0f;
        cuaVar.e = ((float) Math.abs(Math.sin(atan2) * cff.a(f, f2, f5, f6))) / 2.0f;
        cuaVar.b = (f + f5) / 2.0f;
        cuaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < luaVar.m.size(); i++) {
            ((kua) luaVar.m.get(i)).a();
        }
    }
}
