package defpackage;
public final class iua extends kua {
    public final byte f;
    public final hua g;
    public final lua h;

    public iua(lua luaVar, hua huaVar, byte b) {
        this.f = b;
        this.h = luaVar;
        this.g = huaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        lua luaVar = this.h;
        switch (b) {
            case 0:
                cua cuaVar = luaVar.h;
                float f = cuaVar.i;
                float f2 = cuaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                cua cuaVar2 = luaVar.h;
                float f3 = cuaVar2.d;
                float f4 = cuaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        hua huaVar = this.g;
        lua luaVar = this.h;
        switch (b) {
            case 0:
                cua cuaVar = luaVar.h;
                cuaVar.i = f;
                cuaVar.j = f2;
                this.d = f;
                this.e = f2;
                huaVar.a();
                return;
            default:
                cua cuaVar2 = luaVar.h;
                cuaVar2.d = f;
                cuaVar2.e = f2;
                this.d = f;
                this.e = f2;
                huaVar.a();
                return;
        }
    }
}
